package p000a;

import android.content.Context;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.y7 */
/* JADX INFO: loaded from: classes10.dex */
public final class C0253y7 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0153o7.a m156a(int i3) {
        return new InterfaceC0153o7.a(i3, CollectionsKt.m151042n());
    }

    /* JADX INFO: renamed from: b */
    public static final String m157b(InterfaceC0153o7 interfaceC0153o7, Context context) {
        String string;
        Intrinsics.m151744j(interfaceC0153o7, "<this>");
        Intrinsics.m151744j(context, "context");
        if (interfaceC0153o7 instanceof InterfaceC0153o7.b) {
            return ((InterfaceC0153o7.b) interfaceC0153o7).f848a.toString();
        }
        if (!(interfaceC0153o7 instanceof InterfaceC0153o7.a)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC0153o7.a aVar = (InterfaceC0153o7.a) interfaceC0153o7;
        if (aVar.f847b.isEmpty()) {
            string = context.getString(aVar.f846a);
        } else {
            int size = aVar.f847b.size();
            Object[] objArr = new Object[size];
            for (int i3 = 0; i3 < size; i3++) {
                Object objM157b = aVar.f847b.get(i3);
                if (objM157b instanceof InterfaceC0153o7) {
                    objM157b = m157b((InterfaceC0153o7) objM157b, context);
                }
                objArr[i3] = objM157b;
            }
            string = context.getString(aVar.f846a, Arrays.copyOf(objArr, size));
        }
        Intrinsics.m151743i(string, "{\n        if (args.isEmp…d, *args)\n        }\n    }");
        return string;
    }
}
