package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.json.C14170v8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public class JvmDescriptorTypeWriter<T> {

    /* JADX INFO: renamed from: a */
    private final JvmTypeFactory f177897a;

    /* JADX INFO: renamed from: b */
    private int f177898b;

    /* JADX INFO: renamed from: c */
    private Object f177899c;

    /* JADX INFO: renamed from: a */
    public void m154143a() {
    }

    /* JADX INFO: renamed from: b */
    public void m154144b() {
        if (this.f177899c == null) {
            this.f177898b++;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m154145c(Object objectType) {
        Intrinsics.m151744j(objectType, "objectType");
        m154146d(objectType);
    }

    /* JADX INFO: renamed from: d */
    protected final void m154146d(Object type) {
        Intrinsics.m151744j(type, "type");
        if (this.f177899c == null) {
            if (this.f177898b > 0) {
                type = this.f177897a.mo154173a(StringsKt.m157959F(C14170v8.i.f104246d, this.f177898b) + this.f177897a.mo154177e(type));
            }
            this.f177899c = type;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m154147e(Name name, Object type) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(type, "type");
        m154146d(type);
    }
}
