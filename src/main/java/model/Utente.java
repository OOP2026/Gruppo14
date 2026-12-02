package model;
@SuppressWarnings({"java:S107","all"})
public class Utente {
    protected String nome;
    protected String cognome;
    protected String email;
    protected String login;
    protected String password;
    /**
     * Constructor of class Utente:
     * @param nome: name of the user
     * @param cognome: surname of the user
     * @param email: email of the user
     * @param login: login(username) of the user
     * @param password: password of the user
     */
    public Utente(String nome,String cognome,String email,String login,String password) {
        this.nome=nome;
        this.cognome=cognome;
        this.email=email;
        this.login=login;
        this.password=password;
    }
    /**
     * Returns name user
     * @return nome
     */
    public String getNome() {
        return nome;
    }
    /**
     * Returns surname user
     * @return cognome
     */
    public String getCognome() {
        return cognome;
    }
    /**
     * Returns email user
     * @return email
     */
    public String getEmail() {
        return email;
    }
    /**
     * Returns password user
     * @return password
     */
    public String getPassword() {
        return password;
    }
    /**
     * Allows a generic user to authenticate in the system
     * @param email:
     * @param login:
     * @param password:
     * @return true o false, to accept or reject the authentication
     */
    public boolean login(String email,String login,String password) {
        return this.email.equals(email) && this.login.equals(login) && this.password.equals(password);
    }
    /**
     * Returns login(username) user
     * @return login
     */
    public String getLogin() {
        return login;
    }
    /**
     * Set new username to the user
     * @param login:
     */
    public void setLogin(String login) {
        this.login = login;
    }

    /**
     * Set new email to the user
     * @param email
     */
    public void setEmail(String email){this.email=email;}

    /**
     * Set new password to the user
     * @param password
     */
    public void setPassword(String password){this.password=password;}

    /**
     * Identifies a generic user based on email domain
     * @return invalid email if the email is null or empty, the rule if the email contains @domain else external user
     */
    public String identificaUtente(){
        if(email==null || email.isEmpty()){
            return "Email non valida";
        }
        String emailLower=email.toLowerCase();
        if(emailLower.contains("@studenti")){
            return "Studente";
        }
        else if(emailLower.contains("@docenti")){
            return "Docente";
        }
        else if(emailLower.contains("@responsabili")){
            return "Responsabile";
        }else{
            return "Utente esterno/sconosciuto";
        }
    }
}





