package org.apache.commons.codec;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class Resources {
    /* JADX INFO: renamed from: a */
    public static InputStream m161973a(String str) {
        InputStream resourceAsStream = Resources.class.getClassLoader().getResourceAsStream(str);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        throw new IllegalArgumentException("Unable to resolve required resource: " + str);
    }
}
