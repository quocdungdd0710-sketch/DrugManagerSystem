package Ban1;
/**
 * Lớp LoginView - Đây là nơi duy nhất chứa code Swing.
 */
public interface ILoginView  {

	public void showForm();
	public LoginDTO getLoginInfo() ;
	public void showError(String validationError) ;
	public void showSuccess() ;
	public void navigateTo(String targetView) ;

}