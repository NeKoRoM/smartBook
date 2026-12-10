package androidx.constraintlayout.core.dsl;

import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes12.dex */
public class Ref {

    /* JADX INFO: renamed from: a */
    private String f32166a;

    /* JADX INFO: renamed from: b */
    private float f32167b;

    /* JADX INFO: renamed from: c */
    private float f32168c;

    /* JADX INFO: renamed from: d */
    private float f32169d;

    public String toString() {
        String str = this.f32166a;
        if (str == null || str.length() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z2 = (Float.isNaN(this.f32167b) && Float.isNaN(this.f32168c) && Float.isNaN(this.f32169d)) ? false : true;
        if (z2) {
            sb.append(C14170v8.i.f104246d);
        }
        sb.append("'");
        sb.append(this.f32166a);
        sb.append("'");
        if (!Float.isNaN(this.f32169d)) {
            sb.append(StringUtils.COMMA);
            sb.append(!Float.isNaN(this.f32167b) ? this.f32167b : 0.0f);
            sb.append(StringUtils.COMMA);
            sb.append(Float.isNaN(this.f32168c) ? 0.0f : this.f32168c);
            sb.append(StringUtils.COMMA);
            sb.append(this.f32169d);
        } else if (!Float.isNaN(this.f32168c)) {
            sb.append(StringUtils.COMMA);
            sb.append(Float.isNaN(this.f32167b) ? 0.0f : this.f32167b);
            sb.append(StringUtils.COMMA);
            sb.append(this.f32168c);
        } else if (!Float.isNaN(this.f32167b)) {
            sb.append(StringUtils.COMMA);
            sb.append(this.f32167b);
        }
        if (z2) {
            sb.append(C14170v8.i.f104248e);
        }
        sb.append(StringUtils.COMMA);
        return sb.toString();
    }
}
