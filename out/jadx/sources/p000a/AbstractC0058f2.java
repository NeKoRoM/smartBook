package p000a;

import androidx.p504lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.f2 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC0058f2 extends ViewModel {

    /* JADX INFO: renamed from: c */
    public final C0125m f382c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0087i1 f383d;

    /* JADX INFO: renamed from: f */
    public AbstractC0227w1.a f384f;

    /* JADX INFO: renamed from: g */
    public AbstractC0227w1.b f385g;

    /* JADX INFO: renamed from: a.f2$a */
    public interface a {
    }

    /* JADX INFO: renamed from: a.f2$b */
    /* JADX INFO: loaded from: classes5.dex */
    public enum b {
        ON_CANCEL,
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY
    }

    public AbstractC0058f2(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract) {
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        this.f382c = dynatraceUtil;
        this.f383d = sPayDataContract;
    }

    /* JADX INFO: renamed from: i */
    public static void m52i(AbstractC0058f2 abstractC0058f2, EnumC0095j actionName) {
        abstractC0058f2.getClass();
        Intrinsics.m151744j(actionName, "actionName");
        abstractC0058f2.f382c.getClass();
        C0125m.m115a(actionName, null);
    }

    /* JADX INFO: renamed from: g */
    public void mo53g(a aVar) {
    }

    /* JADX INFO: renamed from: h */
    public void mo54h(b event) {
        Intrinsics.m151744j(event, "event");
        if (event.ordinal() != 0) {
            return;
        }
        C0125m c0125m = this.f382c;
        EnumC0095j enumC0095j = EnumC0095j.f533i;
        c0125m.getClass();
        C0125m.m115a(enumC0095j, null);
        mo55j();
    }

    /* JADX INFO: renamed from: j */
    public void mo55j() {
        AbstractC0227w1.a aVar = this.f384f;
        if (aVar != null) {
            aVar.invoke();
        }
        AbstractC0227w1.b bVar = this.f385g;
        if (bVar != null) {
            bVar.invoke();
        }
    }
}
