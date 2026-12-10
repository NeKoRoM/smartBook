package androidx.core.net;

import android.net.Uri;
import com.json.C13832nb;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class MailTo {

    /* JADX INFO: renamed from: a */
    private HashMap f35673a;

    public String toString() {
        StringBuilder sb = new StringBuilder("mailto:");
        sb.append('?');
        for (Map.Entry entry : this.f35673a.entrySet()) {
            sb.append(Uri.encode((String) entry.getKey()));
            sb.append(C13832nb.f102278T);
            sb.append(Uri.encode((String) entry.getValue()));
            sb.append('&');
        }
        return sb.toString();
    }
}
