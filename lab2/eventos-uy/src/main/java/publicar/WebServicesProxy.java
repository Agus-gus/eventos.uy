package publicar;

public class WebServicesProxy implements publicar.WebServices {
  private String _endpoint = null;
  private publicar.WebServices webServices = null;
  
  public WebServicesProxy() {
    _initWebServicesProxy();
  }
  
  public WebServicesProxy(String endpoint) {
    _endpoint = endpoint;
    _initWebServicesProxy();
  }
  
  private void _initWebServicesProxy() {
    try {
      webServices = (new publicar.WebServicesServiceLocator()).getWebServicesPort();
      if (webServices != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)webServices)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)webServices)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (webServices != null)
      ((javax.xml.rpc.Stub)webServices)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public publicar.WebServices getWebServices() {
    if (webServices == null)
      _initWebServicesProxy();
    return webServices;
  }
  
  public void altaUsuario(publicar.DtUsuario arg0) throws java.rmi.RemoteException, publicar.UsuarioNicknameRepetido, publicar.UsuarioEmailRepetido, publicar.InstitucionNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    webServices.altaUsuario(arg0);
  }
  
  public java.lang.String[] listarInstituciones() throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarInstituciones();
  }
  
  public java.lang.String[] listarOrganizadores() throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarOrganizadores();
  }
  
  public void altaTipoRegistro(publicar.DtTipoRegistro arg0) throws java.rmi.RemoteException, publicar.EdicionNoExiste, publicar.TipoRegistroYaExiste{
    if (webServices == null)
      _initWebServicesProxy();
    webServices.altaTipoRegistro(arg0);
  }
  
  public publicar.DtTipoRegistro getTipoRegistro(java.lang.String arg0, java.lang.String arg1) throws java.rmi.RemoteException, publicar.EdicionNoExiste, publicar.TipoRegistroNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.getTipoRegistro(arg0, arg1);
  }
  
  public void altaPatrocinio(publicar.DtPatrocinio arg0) throws java.rmi.RemoteException, publicar.EdicionNoExiste, publicar.TipoRegistroNoExiste, publicar.CostoRegistrosGratuitos, publicar.InstitucionNoExiste, publicar.YaExistePatrocinio{
    if (webServices == null)
      _initWebServicesProxy();
    webServices.altaPatrocinio(arg0);
  }
  
  public publicar.DtRegistro getRegistro(java.lang.String arg0, java.lang.String arg1) throws java.rmi.RemoteException, publicar.UsuarioNoExiste, publicar.RegistroNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.getRegistro(arg0, arg1);
  }
  
  public void modificarUsuario(publicar.DtUsuario arg0) throws java.rmi.RemoteException, publicar.UsuarioNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    webServices.modificarUsuario(arg0);
  }
  
  public publicar.DtPatrocinio getPatrocinio(java.lang.String arg0, java.lang.String arg1) throws java.rmi.RemoteException, publicar.EdicionNoExiste, publicar.PatrocinioNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.getPatrocinio(arg0, arg1);
  }
  
  public java.lang.String[] listarRegistrosDe(java.lang.String arg0) throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarRegistrosDe(arg0);
  }
  
  public java.lang.String[] listarAsistentes() throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarAsistentes();
  }
  
  public java.lang.String[] listarCategorias() throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarCategorias();
  }
  
  public java.lang.String[] listarEventos() throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarEventos();
  }
  
  public void altaInstitucion(publicar.DtInstitucion arg0) throws java.rmi.RemoteException, publicar.InstitucionYaExiste{
    if (webServices == null)
      _initWebServicesProxy();
    webServices.altaInstitucion(arg0);
  }
  
  public void altaEdicion(publicar.DtEdicion arg0) throws java.rmi.RemoteException, publicar.EdicionYaExiste, publicar.EventoNoExiste, publicar.OrganizadorNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    webServices.altaEdicion(arg0);
  }
  
  public java.lang.String[] listarUsuarios() throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarUsuarios();
  }
  
  public void altaEvento(publicar.DtEvento arg0) throws java.rmi.RemoteException, publicar.EventoYaExiste{
    if (webServices == null)
      _initWebServicesProxy();
    webServices.altaEvento(arg0);
  }
  
  public publicar.DtEdicion getEdicion(java.lang.String arg0) throws java.rmi.RemoteException, publicar.EdicionNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.getEdicion(arg0);
  }
  
  public publicar.DtEvento getEvento(java.lang.String arg0) throws java.rmi.RemoteException, publicar.EventoNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.getEvento(arg0);
  }
  
  public publicar.DtUsuario getUsuario(java.lang.String arg0) throws java.rmi.RemoteException, publicar.UsuarioNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.getUsuario(arg0);
  }
  
  public void setEstado(java.lang.String arg0, java.lang.String arg1) throws java.rmi.RemoteException, publicar.EdicionNoExiste, publicar.EstadoNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    webServices.setEstado(arg0, arg1);
  }
  
  public void registrarUsuarioAEvento(publicar.DtRegistro arg0) throws java.rmi.RemoteException, publicar.EdicionNoExiste, publicar.CodigoIncorrecto, publicar.AsistenteNoExiste, publicar.PatrocinioNoExiste, publicar.TipoRegistroNoExiste, publicar.TipoRegistroSinCupo, publicar.RegistroYaExiste{
    if (webServices == null)
      _initWebServicesProxy();
    webServices.registrarUsuarioAEvento(arg0);
  }
  
  public publicar.DtUsuario getUsuarioEmail(java.lang.String arg0) throws java.rmi.RemoteException, publicar.UsuarioNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.getUsuarioEmail(arg0);
  }
  
  public publicar.DtInstitucion getInstitucion(java.lang.String arg0) throws java.rmi.RemoteException, publicar.InstitucionNoExiste{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.getInstitucion(arg0);
  }
  
  public java.lang.String[] listarEdiciones() throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarEdiciones();
  }
  
  public publicar.DtUsuario[] listarDTUsuarios() throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarDTUsuarios();
  }
  
  public publicar.DtEvento[] listarDTEventos() throws java.rmi.RemoteException{
    if (webServices == null)
      _initWebServicesProxy();
    return webServices.listarDTEventos();
  }
  
  
}