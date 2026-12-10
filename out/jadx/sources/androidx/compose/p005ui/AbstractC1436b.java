package androidx.compose.p005ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.b */
/* JADX INFO: loaded from: classes11.dex */
public abstract /* synthetic */ class AbstractC1436b {
    /* JADX INFO: renamed from: a */
    public static boolean m17023a(Modifier.Element element, Function1 function1) {
        return ((Boolean) function1.invoke(element)).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static Object m17024b(Modifier.Element element, Object obj, Function2 function2) {
        return function2.invoke(obj, element);
    }
}
