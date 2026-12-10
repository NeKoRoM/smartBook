package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.Iterator;
import java.util.ServiceLoader;
import p431r.AbstractC26037a;
import p431r.AbstractC26038b;
import p431r.AbstractC26041e;
import p431r.AbstractC26042f;

/* JADX INFO: loaded from: classes9.dex */
public class NioPathDeserializer extends StdScalarDeserializer<Path> {

    /* JADX INFO: renamed from: g */
    private static final boolean f70794g;

    static {
        boolean z2 = false;
        for (File file : File.listRoots()) {
            String path = file.getPath();
            if (path.length() >= 2 && Character.isLetter(path.charAt(0)) && path.charAt(1) == ':') {
                z2 = true;
                break;
            }
        }
        f70794g = z2;
    }

    public NioPathDeserializer() {
        super(AbstractC26037a.m165421a());
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public Path deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) {
        if (!jsonParser.mo61993L0(JsonToken.VALUE_STRING)) {
            return AbstractC26038b.m165422a(deserializationContext.m63069j0(AbstractC26037a.m165421a(), jsonParser));
        }
        String strMo62018j0 = jsonParser.mo62018j0();
        if (strMo62018j0.indexOf(58) < 0) {
            return Paths.get(strMo62018j0, new String[0]);
        }
        if (f70794g && strMo62018j0.length() >= 2 && Character.isLetter(strMo62018j0.charAt(0)) && strMo62018j0.charAt(1) == ':') {
            return Paths.get(strMo62018j0, new String[0]);
        }
        try {
            URI uri = new URI(strMo62018j0);
            try {
                return Paths.get(uri);
            } catch (FileSystemNotFoundException e3) {
                try {
                    String scheme = uri.getScheme();
                    Iterator it = ServiceLoader.load(AbstractC26041e.m165425a()).iterator();
                    while (it.hasNext()) {
                        FileSystemProvider fileSystemProviderM165426a = AbstractC26042f.m165426a(it.next());
                        if (fileSystemProviderM165426a.getScheme().equalsIgnoreCase(scheme)) {
                            return fileSystemProviderM165426a.getPath(uri);
                        }
                    }
                    return AbstractC26038b.m165422a(deserializationContext.m63062b0(handledType(), strMo62018j0, e3));
                } catch (Throwable th) {
                    th.addSuppressed(e3);
                    return AbstractC26038b.m165422a(deserializationContext.m63062b0(handledType(), strMo62018j0, th));
                }
            } catch (Throwable th2) {
                return AbstractC26038b.m165422a(deserializationContext.m63062b0(handledType(), strMo62018j0, th2));
            }
        } catch (URISyntaxException e4) {
            return AbstractC26038b.m165422a(deserializationContext.m63062b0(handledType(), strMo62018j0, e4));
        }
    }
}
