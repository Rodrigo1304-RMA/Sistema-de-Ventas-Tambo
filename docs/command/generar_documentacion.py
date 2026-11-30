from pathlib import Path
from PIL import Image, ImageDraw, ImageFont
from html import escape
import math

root=Path(__file__).resolve().parents[2]
out=root/'docs'/'command'
out.mkdir(parents=True,exist_ok=True)
W,H,S=1600,1040,2
im=Image.new('RGB',(W*S,H*S),'white')
d=ImageDraw.Draw(im)
svg=[f'<svg xmlns="http://www.w3.org/2000/svg" width="{W}" height="{H}" viewBox="0 0 {W} {H}" role="img" aria-labelledby="title desc">', '<title id="title">UML de Command para reimpresión de comprobantes</title>', '<desc id="desc">Sistema configura un comando en InvocadorComando. ComandoGenerarComprobante implementa IComando y delega en IEmisorComprobante. VentaFacade implementa IEmisorComprobante.</desc>', '<rect width="1600" height="1040" fill="white"/>']
def font(size,bold=False):
    return ImageFont.truetype('C:/Windows/Fonts/'+('arialbd.ttf' if bold else 'arial.ttf'),size*S)
def text(x,y,t,size=20,bold=False,center=False,color='#152536'):
    d.text((x*S,y*S),t,font=font(size,bold),fill=color,anchor='mt' if center else 'lt')
    svg.append(f'<text x="{x}" y="{y+size}" font-family="Arial,sans-serif" font-size="{size}" font-weight="{"bold" if bold else "normal"}" text-anchor="{"middle" if center else "start"}" fill="{color}">{escape(t)}</text>')
def rect(x,y,w,h,fill='white',stroke='#34495e'):
    d.rectangle((x*S,y*S,(x+w)*S,(y+h)*S),fill=fill,outline=stroke,width=2*S)
    svg.append(f'<rect x="{x}" y="{y}" width="{w}" height="{h}" fill="{fill}" stroke="{stroke}" stroke-width="2"/>')
def line(points,dash=False):
    for p,q in zip(points,points[1:]):
        length=math.dist(p,q)
        if not dash:d.line([(p[0]*S,p[1]*S),(q[0]*S,q[1]*S)],fill='#34495e',width=2*S)
        elif length:
            for a in range(0,int(length),14):
                b=min(a+8,length)
                d.line([((p[0]+(q[0]-p[0])*v/length)*S,(p[1]+(q[1]-p[1])*v/length)*S) for v in (a,b)],fill='#34495e',width=2*S)
    svg.append('<polyline points="'+' '.join(f'{x},{y}' for x,y in points)+'" fill="none" stroke="#34495e" stroke-width="2"'+(' stroke-dasharray="8 6"' if dash else '')+'/>')
def arrow(points,kind='association'):
    line(points,kind in ('realization','dependency'))
    p,q=points[-2:];a=math.atan2(q[1]-p[1],q[0]-p[0]);r=18
    sides=[(q[0]-r*math.cos(a+t),q[1]-r*math.sin(a+t)) for t in (-.5,.5)]
    if kind=='realization':
        pts=[q,*sides]
        d.polygon([(x*S,y*S) for x,y in pts],fill='white',outline='#34495e',width=2*S)
        svg.append('<polygon points="'+' '.join(f'{x},{y}' for x,y in pts)+'" fill="white" stroke="#34495e" stroke-width="2"/>')
    else:line([sides[0],q,sides[1]])
def box(x,y,w,h,role,name,attrs,methods):
    rect(x,y,w,h);rect(x,y,w,76,'#eef3f7')
    text(x+w/2,y+10,role,17,center=True)
    text(x+w/2,y+36,name,22,True,True)
    pos=y+92
    for t in attrs:text(x+16,pos,t,18);pos+=27
    divider=max(y+120,pos+5);line([(x,divider),(x+w,divider)])
    pos=divider+15
    for t in methods:
        size=18
        while d.textlength(t,font=font(size))>(w-32)*S:size-=1
        text(x+16,pos,t,size);pos+=27

text(40,25,'Command en la reimpresión de comprobantes',32,True)
text(40,72,'Sistema de Ventas Tambo · UML de las clases y miembros relevantes',21)
# Asociaciones y dependencias separadas para mantener visible cada rol.
arrow([(480,235),(600,235)])
text(492,198,'usa 1',17)
arrow([(220,390),(220,540)])
text(235,458,'usa 1',17)
arrow([(430,390),(430,455),(1160,455),(1160,510)],'dependency')
text(665,424,'«create» configura receptor e idVenta',18)
arrow([(1030,235),(1140,235)])
text(1040,195,'0..1',17)
arrow([(1320,510),(1320,325)],'realization')
arrow([(1060,640),(960,640)])
text(985,604,'1',18)
arrow([(430,640),(540,640)],'realization')

box(40,150,440,240,'«Client»  Vista','Sistema',[
    '~ ventaFacade: VentaFacade',
    '- invocadorComprobante: InvocadorComando'],[
    '- btnPdfVentasActionPerformed(',
    '    evt: ActionEvent): void'])
box(600,150,430,220,'«Invoker»  Controlador','InvocadorComando',[
    '- comando: IComando'],[
    '+ setComando(comando: IComando): void',
    '+ ejecutar(): boolean'])
box(1140,150,420,175,'«interface»  Interfaces','IComando',[],['+ ejecutar(): boolean'])
box(1060,510,500,260,'«ConcreteCommand»  Comando','ComandoGenerarComprobante',[
    '- emisor: IEmisorComprobante {readOnly}',
    '- idVenta: int {readOnly}'],[
    '+ ComandoGenerarComprobante(',
    '    emisor: IEmisorComprobante, idVenta: int)',
    '+ ejecutar(): boolean'])
box(540,550,420,175,'«interface»  Interfaces','IEmisorComprobante',[],[
    '+ imprimirComprobante(idVenta: int): boolean'])
box(40,540,390,210,'«Receiver»  Fachada','VentaFacade',[],[
    '+ imprimirComprobante(',
    '    idVenta: int): boolean'])

text(40,825,'Lectura del diagrama',22,True)
arrow([(40,890),(135,890)]);text(155,875,'Asociación navegable: referencia conservada por el objeto.',19)
arrow([(40,935),(135,935)],'realization');text(155,920,'Realización: la clase implementa el contrato de la interfaz.',19)
arrow([(40,980),(135,980)],'dependency');text(155,965,'Dependencia de creación. + público   - privado   ~ acceso de paquete.',19)
text(860,875,'Se omiten otros miembros de Sistema y VentaFacade.',18)
text(860,910,'Command solicita la acción; Facade coordina su ejecución.',18)
text(860,945,'El contrato del comando no incluye deshacer.',18)
svg.append('</svg>')
(out/'UML_Command.svg').write_text('\n'.join(svg),encoding='utf-8')
im.save(out/'UML_Command.png')

puml='''@startuml
title Command en la reimpresión de comprobantes
skinparam classAttributeIconSize 0
skinparam shadowing false
skinparam backgroundColor white
left to right direction
class "Vista.Sistema" as Sistema <<Client>> {
 ~ventaFacade: VentaFacade
 -invocadorComprobante: InvocadorComando
 -btnPdfVentasActionPerformed(evt: ActionEvent): void
}
class "Controlador.InvocadorComando" as Invocador <<Invoker>> {
 -comando: IComando
 +setComando(comando: IComando): void
 +ejecutar(): boolean
}
interface "Interfaces.IComando" as IComando {
 +ejecutar(): boolean
}
class "Comando.ComandoGenerarComprobante" as Comando <<ConcreteCommand>> {
 -emisor: IEmisorComprobante {readOnly}
 -idVenta: int {readOnly}
 +ComandoGenerarComprobante(emisor: IEmisorComprobante, idVenta: int)
 +ejecutar(): boolean
}
interface "Interfaces.IEmisorComprobante" as Emisor {
 +imprimirComprobante(idVenta: int): boolean
}
class "Fachada.VentaFacade" as Facade <<Receiver>> {
 +imprimirComprobante(idVenta: int): boolean
}
Sistema --> "1" Invocador : invocadorComprobante
Sistema --> "1" Facade : ventaFacade
Sistema ..> Comando : <<create>>
Invocador --> "0..1" IComando : comando
Comando ..|> IComando
Comando --> "1" Emisor : emisor
Facade ..|> Emisor
note bottom of Facade
 Otros miembros omitidos.
 La fachada conserva la consulta
 y generación del comprobante.
end note
@enduml
'''
(out/'UML_Command.puml').write_text(puml,encoding='utf-8')

roles=[('Client','Vista.Sistema','Valida la fila y el ID; crea el comando con la fachada y configura el Invoker.'),('Command','Interfaces.IComando','Declara boolean ejecutar().'),('ConcreteCommand','Comando.ComandoGenerarComprobante','Conserva el receptor y el ID; delega y devuelve el resultado.'),('Invoker','Controlador.InvocadorComando','Mantiene IComando y lo ejecuta sin conocer PDF ni MySQL.'),('Contrato del receptor','Interfaces.IEmisorComprobante','Expone imprimirComprobante(int idVenta).'),('Receiver','Fachada.VentaFacade','Consulta los datos y solicita su representación al generador existente.')]
body='''<h1>Command para reimpresión de comprobantes</h1>
<p>Sistema de Ventas Tambo · Diseño de Patrones · Semana 17</p>
<p>La solicitud de reimpresión se encapsula en un comando que conserva el identificador de venta y el receptor. El Invoker ejecuta esa solicitud y la fachada existente coordina la consulta y generación del comprobante.</p>
<h2>Problema y solución</h2>
<p>Antes, el evento del botón PDF llamaba directamente a VentaFacade.imprimirComprobante. Ahora configura un ComandoGenerarComprobante y solicita su ejecución a InvocadorComando. La vista conserva las validaciones y conoce el comando que crea; el Invoker queda desacoplado de las acciones concretas.</p>
<h2>Diagrama UML de clases</h2><img src="UML_Command.svg" alt="Diagrama UML de Command y su integración con la fachada">
<p>Las líneas discontinuas con triángulo hueco indican implementación de interfaces. Las asociaciones muestran las referencias conservadas. Las multiplicidades describen cada referencia; se omiten miembros ajenos a esta colaboración.</p>
<h2>Roles implementados</h2><table><tr><th>Rol</th><th>Elemento</th><th>Responsabilidad</th></tr>'''
for row in roles:body+='<tr>'+''.join('<td>'+escape(v)+'</td>' for v in row)+'</tr>'
body+='''</table>
<h2>Recorrido de una solicitud</h2><ol>
<li>El usuario selecciona una venta y pulsa PDF.</li>
<li>Sistema comprueba la selección y convierte el ID a un entero positivo. Si la tabla tiene ordenamiento, convierte la fila de la vista al modelo.</li>
<li>La vista crea ComandoGenerarComprobante(ventaFacade, idVenta) y lo configura en el Invoker.</li>
<li>InvocadorComando.ejecutar() llama a IComando.ejecutar().</li>
<li>El comando llama a IEmisorComprobante.imprimirComprobante(idVenta), implementado por VentaFacade.</li>
<li>La fachada obtiene el Comprobante mediante IVentaRepositorio y lo entrega a IGeneradorComprobante. La configuración habitual utiliza el generador PDF.</li>
<li>El resultado booleano vuelve a la vista. Si es false, se muestra un aviso. Si ocurre una RuntimeException, la vista registra el detalle y muestra otro aviso.</li></ol>
<h2>Código que conviene mostrar</h2>
<p>Primero muestra el contrato, después la delegación del comando y finalmente la configuración desde la vista.</p>
<pre>public interface IComando {
    boolean ejecutar();
}

// ComandoGenerarComprobante
@Override
public boolean ejecutar() {
    return emisor.imprimirComprobante(idVenta);
}

// Evento del botón PDF en Sistema
invocadorComprobante.setComando(
    new ComandoGenerarComprobante(ventaFacade, idVenta));
if (!invocadorComprobante.ejecutar()) {
    // Aviso de fallo de generación.
}</pre>
<h2>Principios SOLID aplicados</h2>
<ul><li><strong>Responsabilidad única:</strong> la vista valida y presenta; el comando encapsula la solicitud; el Invoker la dispara; la fachada coordina el trabajo existente.</li>
<li><strong>Abierto y cerrado:</strong> un nuevo IComando puede utilizarse sin modificar InvocadorComando. La configuración del nuevo caso sí debe agregarse en su cliente.</li>
<li><strong>Inversión de dependencias:</strong> el comando depende de IEmisorComprobante y el Invoker de IComando.</li>
<li><strong>Segregación de interfaces:</strong> el comando recibe un contrato pequeño; no necesita todas las operaciones de VentaFacade.</li></ul>
<h2>Guion de exposición de dos minutos</h2>
<p>“Mi aporte es el patrón de comportamiento Command en la reimpresión de comprobantes. Antes, el evento del botón PDF llamaba directamente a la fachada. Encapsulé esa solicitud en ComandoGenerarComprobante, que conserva dos datos: el receptor, mediante IEmisorComprobante, y el identificador de la venta.</p>
<p>La vista valida que exista una fila seleccionada y que su identificador sea válido. Después crea el comando, lo configura en InvocadorComando y solicita ejecutarlo. El Invoker solo conoce IComando; no conoce cómo consultar MySQL ni cómo dibujar el PDF.</p>
<p>VentaFacade actúa como Receiver y mantiene el trabajo de integración de mis compañeros: obtiene los datos y utiliza el generador de comprobantes. Command y Facade se complementan: uno representa la solicitud y el otro coordina su realización.</p>
<p>La solución separa responsabilidades y utiliza interfaces para reducir el acoplamiento. Puedo añadir otros comandos sin cambiar el Invoker. Esta implementación no incluye deshacer ni anulación de ventas. Finalmente demuestro una pulsación sin selección y la reimpresión de dos ventas diferentes.”</p>
<h2>Preguntas que puede hacer el docente</h2>
<dl><dt>¿Por qué el comando guarda el ID?</dt><dd>La solicitud conserva el dato necesario para ejecutarse. No necesita leer después un campo Swing que pudo cambiar.</dd>
<dt>¿Por qué no usar solo Facade?</dt><dd>La fachada ya coordina servicios. Command añade un objeto que representa la solicitud y un Invoker que opera mediante un contrato común.</dd>
<dt>¿Command exige deshacer?</dt><dd>No. El contrato implementado solo incluye ejecutar. Deshacer requeriría definir cómo revertir los efectos de una operación concreta.</dd>
<dt>¿La vista queda completamente desacoplada?</dt><dd>No. Sistema sigue siendo el cliente que conoce y construye el comando concreto. El Invoker y el comando dependen de sus respectivas abstracciones.</dd>
<dt>¿Reimprimir modifica stock?</dt><dd>Este recorrido consulta datos y genera el comprobante; no llama al registro de ventas ni a ActualizarStock.</dd>
<dt>¿Se pueden encolar solicitudes?</dt><dd>El objeto comando permite plantear esa extensión, pero no se implementó una cola. La ejecución actual es inmediata y síncrona en el evento Swing.</dd></dl>
<h2>Demostración y evidencias</h2>
<ol><li>Mostrar el proyecto en NetBeans y los cuatro archivos nuevos de Command.</li>
<li>Mostrar VentaFacade implementando IEmisorComprobante y el evento del botón PDF.</li>
<li>Con MySQL de XAMPP encendido, iniciar sesión y abrir Ventas.</li>
<li>Pulsar PDF sin selección y mostrar el aviso.</li>
<li>Seleccionar una venta, generar el PDF y comparar su identificador y datos.</li>
<li>Cerrar el PDF y repetir con otra venta para comprobar el cambio de datos.</li></ol>
<p>Capturas sugeridas: compilación terminada, aviso sin selección y comprobantes de dos ventas. Las capturas reales se obtienen durante la demostración; este material no incluye imágenes simuladas de ejecución.</p>
<h2>Estado de validación y límites</h2>
<p>En los bloques anteriores se compiló el código con compatibilidad Java 8 y se ejecutaron comprobaciones sin JUnit. Las pruebas de los eventos utilizaron JTable real con avisos y receptor simulados; no fueron una ejecución completa de la ventana contra MySQL. El estudiante confirmó posteriormente que la prueba en su NetBeans funcionó correctamente.</p>
<p>El generador existente utiliza venta.pdf en el directorio de documentos predeterminado y puede reemplazarlo. No se añadieron historial, cola, ejecución en segundo plano ni transacciones. La validación del ID en la vista comprueba su formato y que sea positivo; no incorpora una consulta adicional para garantizar que la venta siga existiendo.</p>
<h2>Archivos para entregar o editar</h2><ul>
<li>UML_Command.png: imagen para insertar en el informe o presentación.</li>
<li>UML_Command.svg: diagrama vectorial para ampliar sin perder nitidez.</li>
<li>UML_Command.puml: fuente editable en PlantUML con las mismas clases y relaciones.</li>
<li>Guia_Exposicion_Command.html: esta guía, que puede abrirse en un navegador e imprimirse.</li></ul>
'''
css='''body{max-width:1100px;margin:40px auto;padding:0 26px;font:17px/1.6 Arial,sans-serif;color:#182330}h1{font-size:34px;line-height:1.2}h2{font-size:24px;margin-top:35px}img{display:block;width:100%;height:auto}table{border-collapse:collapse;width:100%;font-size:15px}td,th{border:1px solid #cbd4df;padding:12px;text-align:left;vertical-align:top}th{background:#edf3f7}pre{white-space:pre-wrap;font:14px/1.5 Consolas,monospace;background:#f4f6f8;padding:20px}dt{font-weight:bold;margin-top:18px}dd{margin-left:0}li{margin-bottom:9px}@media print{body{margin:0;max-width:none;font-size:11pt}h1,h2,dt{break-after:avoid}img,tr,pre{break-inside:avoid}h1{font-size:24pt}h2{font-size:16pt}table{font-size:10pt}a{color:inherit}}'''
(out/'Guia_Exposicion_Command.html').write_text('<!doctype html><html lang="es"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Command en Sistema de Ventas Tambo</title><style>'+css+'</style></head><body>'+body+'</body></html>',encoding='utf-8')
print(out)
print('Creados UML_Command.png, UML_Command.svg, UML_Command.puml y Guia_Exposicion_Command.html')
