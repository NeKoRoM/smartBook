package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes8.dex */
public final class NameUtils {

    /* JADX INFO: renamed from: a */
    public static final NameUtils f178768a = new NameUtils();

    /* JADX INFO: renamed from: b */
    private static final Regex f178769b = new Regex("[^\\p{L}\\p{Digit}]");

    private NameUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final Name m155670a(int i3) {
        Name nameM155663g = Name.m155663g("_context_receiver_" + i3);
        Intrinsics.m151743i(nameM155663g, "identifier(\"_context_receiver_$index\")");
        return nameM155663g;
    }

    /* JADX INFO: renamed from: b */
    public static final String m155671b(String name) {
        Intrinsics.m151744j(name, "name");
        return f178769b.m157912j(name, "_");
    }
}
