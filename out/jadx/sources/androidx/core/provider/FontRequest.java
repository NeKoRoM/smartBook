package androidx.core.provider;

import android.util.Base64;
import androidx.core.util.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class FontRequest {

    /* JADX INFO: renamed from: a */
    private final String f35719a;

    /* JADX INFO: renamed from: b */
    private final String f35720b;

    /* JADX INFO: renamed from: c */
    private final String f35721c;

    /* JADX INFO: renamed from: d */
    private final List f35722d;

    /* JADX INFO: renamed from: e */
    private final int f35723e = 0;

    /* JADX INFO: renamed from: f */
    private final String f35724f;

    public FontRequest(String str, String str2, String str3, List list) {
        this.f35719a = (String) Preconditions.m27670h(str);
        this.f35720b = (String) Preconditions.m27670h(str2);
        this.f35721c = (String) Preconditions.m27670h(str3);
        this.f35722d = (List) Preconditions.m27670h(list);
        this.f35724f = m27511a(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    private String m27511a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    /* JADX INFO: renamed from: b */
    public List m27512b() {
        return this.f35722d;
    }

    /* JADX INFO: renamed from: c */
    public int m27513c() {
        return this.f35723e;
    }

    /* JADX INFO: renamed from: d */
    String m27514d() {
        return this.f35724f;
    }

    /* JADX INFO: renamed from: e */
    public String m27515e() {
        return this.f35719a;
    }

    /* JADX INFO: renamed from: f */
    public String m27516f() {
        return this.f35720b;
    }

    /* JADX INFO: renamed from: g */
    public String m27517g() {
        return this.f35721c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f35719a + ", mProviderPackage: " + this.f35720b + ", mQuery: " + this.f35721c + ", mCertificates:");
        for (int i3 = 0; i3 < this.f35722d.size(); i3++) {
            sb.append(" [");
            List list = (List) this.f35722d.get(i3);
            for (int i4 = 0; i4 < list.size(); i4++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i4), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f35723e);
        return sb.toString();
    }
}
