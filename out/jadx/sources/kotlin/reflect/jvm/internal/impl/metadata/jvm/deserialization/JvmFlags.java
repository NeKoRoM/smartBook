package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;

/* JADX INFO: loaded from: classes13.dex */
public final class JvmFlags {

    /* JADX INFO: renamed from: a */
    public static final JvmFlags f178721a = new JvmFlags();

    /* JADX INFO: renamed from: b */
    private static final Flags.BooleanFlagField f178722b = Flags.FlagField.m155390c();

    /* JADX INFO: renamed from: c */
    private static final Flags.BooleanFlagField f178723c;

    /* JADX INFO: renamed from: d */
    private static final Flags.BooleanFlagField f178724d;

    static {
        Flags.BooleanFlagField booleanFlagFieldM155390c = Flags.FlagField.m155390c();
        f178723c = booleanFlagFieldM155390c;
        f178724d = Flags.FlagField.m155389b(booleanFlagFieldM155390c);
    }

    private JvmFlags() {
    }

    /* JADX INFO: renamed from: a */
    public final Flags.BooleanFlagField m155589a() {
        return f178722b;
    }
}
