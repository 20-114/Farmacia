package com.sandoval.chacon.farmacia.util;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class I18nManager {
    private static final String BUNDLE_BASE_NAME = "i18n.messages";
    private static Locale currentLocale = Locale.of("es");
    private static ResourceBundle bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, currentLocale);

    public static void setLocale(Locale locale){
        currentLocale = locale;
        Locale.setDefault(locale);
        bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, currentLocale);
    }

    public static Locale getCurrentLocale(){
        return currentLocale;
    }

    public static ResourceBundle getBundle(){
        return bundle;
    }

    public static String get(String key, Object... params){
        String pattern = bundle.getString(key);
        return params.length > 0 ? MessageFormat.format(pattern, params) : pattern;
    }
}
