package io.github.takkasama.tmarksws.util;

import java.io.InputStream;
import java.text.MessageFormat;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * CLASE QUE TIENE EL OBJETIVO DE GESTIONAR LOS ARCHIVOS DE LOS IDIOMAS VALIDOS
 * DE LA APLICACION
 *
 * NOTA : PARA CUANDO SE HACEN LAS VISTAS SE PROCURAR QUE LOS TEXTOS DE LAS
 * VISTAS TENGAN LA FORMA DE %nombre , DONDE EL NOMBRE SERIA EL NOMBRE AL QUE SE
 * ASOCIA LA PROPIEDAD
 *
 * NOTA : CUANDO SE HACE EN SCENE BUILDER SE SELECCIONA LA OPCION DE
 * MULTILENGUAJE, AL COSTADO DE TEXTO, HAY UNA OPCION DE CONFIUGRACION EN LA QUE
 * SE PUEDE SELECCIONAR LA OPCION DE MULTILENGUAJE, DE OTRO MODO SI SE HACE COMO
 * TEXTO, NO LEE DIRECTAMENTE YA QUE GENERA ALGO COMO /%nombre CUANDO DEBERIA
 * SER %nombre
 *
 * @author takkasama
 */
public class LanguageManager {

    //MANEJO DE SINGLETON PARA USO DE GENERAL DE LOS MISMOS RECURSOS EN TODA LA APLICACION
    private static LanguageManager instance;

    //ESTE REPRENSETARA EL PAQUETE EN EL QUE SE ENCUENTRA, POR DEFECTO RESOURCE BUNDLE LEE LOS PAQUETES DE RECURSOS 
    private final static String BASE_NAME = "io.github.takkasama.tinventoriesws.web.resources";

    private ResourceBundle resourceBundle;

    private LanguageManager() {
        this.resourceBundle = ResourceBundle.getBundle(BASE_NAME, Locale.of("en", "US"));
    }

    public static LanguageManager getInstance() {
        if (instance == null)
            synchronized (LanguageManager.class) {
            if (instance == null) {
                instance = new LanguageManager();
            }
        }
        return instance;
    }

    /**
     *
     * @return ingles_lenguaje - US
     */
    public ResourceBundle getDefault() {
        return setLanguage("en");
    }

    /**
     *
     * @param language [valores validos "es" || "en"]
     * @return retorna resource bundle, para el cambio del lenguage, si no es
     * valido retorno [null]
     */
    public ResourceBundle setLanguage(String language) {
        if (language == null || language.isBlank() || verifyLanguage(language)) {
            return null;
        }
        if (language.equalsIgnoreCase("es")) {
            resourceBundle = ResourceBundle.getBundle(BASE_NAME, getLanguage(language));
        }
        if (language.equalsIgnoreCase("en")) {
            resourceBundle = ResourceBundle.getBundle(BASE_NAME, getLanguage(language));
        }

        return resourceBundle;
    }

    public ResourceBundle getCurrent() {
        return resourceBundle;
    }

    /**
     * @param tag : Nombre de la propiedad
     * @param parameters : Parametros que tiene la propieddad
     *
     * @return texto parametrizado obtenido la propiedad consecuente
     *
     * Este metodo tiene el objetivo de obtener el texto con parametros
     * aplicando el multilenguaje. Nota : Tener cuidado a la hora del ingreso de
     * [tag], dado que tiene que ser identico a cuando se escribe en el archivo
     * de propiedad de idioma
     *
     */
    public String getMessageWithParameters(String tag, String... parameters) {
        return MessageFormat.format(getMessage(tag), (Object[]) parameters);
    }

    public String getMessage(String tag) {
        return resourceBundle.getString(tag);
    }

    public String getMessages(List<String> tags) {
        String messages = "";

        for (String s : tags) {
            messages += getMessage(s) + " ";
        }

        return messages;
    }

    private boolean verifyLanguage(String langauge) {
        if (langauge == null || langauge.isBlank()) {
            return false;
        }

        ResourceBundle r = ResourceBundle.getBundle(BASE_NAME + "lg_avalible");
        String value = r.getString(langauge);

        return value != null && !value.isBlank();
    }

    private Locale getLanguage(String language) {
        ResourceBundle r = ResourceBundle.getBundle(BASE_NAME + "lg_avalible");
        String value = r.getString(language);

        String lg = value.substring(0, value.indexOf("_"));
        String co = value.substring(value.indexOf("_") + 1);

        return Locale.of(lg, co);
    }
}
