package org.owasp.webgoat.plugin;

/**
 * Interface with constants so we can easily change the flags
 *
 * @author nbaars
 * @since 3/23/17.
 */
public interface SolutionConstants {

    //TODO should be random generated when starting the server
    String PASSWORD = System.getenv("WEBGOAT_ADMIN_PASSWORD");
    String SUPER_COUPON_CODE = System.getenv("SUPER_COUPON_CODE");
    String PASSWORD_TOM = System.getenv("PASSWORD_TOM");
    String PASSWORD_LARRY = System.getenv("PASSWORD_LARRY");
    String JWT_PASSWORD = System.getenv("JWT_PASSWORD");
    String ADMIN_PASSWORD_LINK = System.getenv("ADMIN_PASSWORD_LINK");
    String PASSWORD_TOM_9 = System.getenv("PASSWORD_TOM_9");
    String TOM_EMAIL = "tom@webgoat-cloud.org";
}