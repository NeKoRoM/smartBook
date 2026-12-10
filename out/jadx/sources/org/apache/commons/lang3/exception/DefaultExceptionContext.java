package org.apache.commons.lang3.exception;

import com.json.C14170v8;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: loaded from: classes11.dex */
public class DefaultExceptionContext implements ExceptionContext, Serializable {

    /* JADX INFO: renamed from: b */
    private final List f185641b = new ArrayList();

    @Override // org.apache.commons.lang3.exception.ExceptionContext
    /* JADX INFO: renamed from: a */
    public String mo163317a(String str) {
        String string;
        StringBuilder sb = new StringBuilder(256);
        if (str != null) {
            sb.append(str);
        }
        if (!this.f185641b.isEmpty()) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append("Exception Context:\n");
            int i3 = 0;
            for (Pair pair : this.f185641b) {
                sb.append("\t[");
                i3++;
                sb.append(i3);
                sb.append(':');
                sb.append((String) pair.getKey());
                sb.append(C14170v8.i.f104242b);
                Object value = pair.getValue();
                if (value == null) {
                    sb.append("null");
                } else {
                    try {
                        string = value.toString();
                    } catch (Exception e3) {
                        string = "Exception thrown on toString(): " + ExceptionUtils.m163318a(e3);
                    }
                    sb.append(string);
                }
                sb.append("]\n");
            }
            sb.append("---------------------------------");
        }
        return sb.toString();
    }
}
