package androidx.constraintlayout.core.dsl;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public class Keys {
    /* JADX INFO: renamed from: a */
    protected void m24489a(StringBuilder sb, String str, float f3) {
        if (Float.isNaN(f3)) {
            return;
        }
        sb.append(str);
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append(f3);
        sb.append(",\n");
    }

    /* JADX INFO: renamed from: b */
    protected void m24490b(StringBuilder sb, String str, String str2) {
        if (str2 != null) {
            sb.append(str);
            sb.append(":'");
            sb.append(str2);
            sb.append("',\n");
        }
    }

    /* JADX INFO: renamed from: c */
    protected void m24491c(StringBuilder sb, String str, float[] fArr) {
        if (fArr != null) {
            sb.append(str);
            sb.append("percentWidth:");
            sb.append(Arrays.toString(fArr));
            sb.append(",\n");
        }
    }

    /* JADX INFO: renamed from: d */
    protected void m24492d(StringBuilder sb, String str, String[] strArr) {
        if (strArr != null) {
            sb.append(str);
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(m24493e(strArr));
            sb.append(",\n");
        }
    }

    /* JADX INFO: renamed from: e */
    protected String m24493e(String[] strArr) {
        StringBuilder sb = new StringBuilder(C14170v8.i.f104246d);
        int i3 = 0;
        while (i3 < strArr.length) {
            sb.append(i3 == 0 ? "'" : ",'");
            sb.append(strArr[i3]);
            sb.append("'");
            i3++;
        }
        sb.append(C14170v8.i.f104248e);
        return sb.toString();
    }
}
