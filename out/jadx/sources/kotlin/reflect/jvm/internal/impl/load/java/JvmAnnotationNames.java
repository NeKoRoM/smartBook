package kotlin.reflect.jvm.internal.impl.load.java;

import com.kursx.smartbook.p211db.model.Word;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;

/* JADX INFO: loaded from: classes13.dex */
public final class JvmAnnotationNames {

    /* JADX INFO: renamed from: a */
    public static final FqName f177362a;

    /* JADX INFO: renamed from: b */
    public static final String f177363b;

    /* JADX INFO: renamed from: c */
    public static final Name f177364c;

    /* JADX INFO: renamed from: d */
    public static final FqName f177365d;

    /* JADX INFO: renamed from: e */
    public static final FqName f177366e;

    /* JADX INFO: renamed from: f */
    public static final FqName f177367f;

    /* JADX INFO: renamed from: g */
    public static final FqName f177368g;

    /* JADX INFO: renamed from: h */
    public static final FqName f177369h;

    /* JADX INFO: renamed from: i */
    public static final FqName f177370i;

    /* JADX INFO: renamed from: j */
    public static final FqName f177371j;

    /* JADX INFO: renamed from: k */
    public static final FqName f177372k;

    /* JADX INFO: renamed from: l */
    public static final FqName f177373l;

    /* JADX INFO: renamed from: m */
    public static final FqName f177374m;

    /* JADX INFO: renamed from: n */
    public static final FqName f177375n;

    /* JADX INFO: renamed from: o */
    public static final FqName f177376o;

    /* JADX INFO: renamed from: p */
    public static final FqName f177377p;

    /* JADX INFO: renamed from: q */
    public static final FqName f177378q;

    /* JADX INFO: renamed from: r */
    public static final FqName f177379r;

    /* JADX INFO: renamed from: s */
    public static final FqName f177380s;

    /* JADX INFO: renamed from: t */
    public static final String f177381t;

    /* JADX INFO: renamed from: u */
    public static final FqName f177382u;

    /* JADX INFO: renamed from: v */
    public static final FqName f177383v;

    static {
        FqName fqName = new FqName("kotlin.Metadata");
        f177362a = fqName;
        f177363b = "L" + JvmClassName.m156657c(fqName).m156660f() + Word.TAGS_SPLITTER;
        f177364c = Name.m155663g("value");
        f177365d = new FqName(Target.class.getName());
        f177366e = new FqName(ElementType.class.getName());
        f177367f = new FqName(Retention.class.getName());
        f177368g = new FqName(RetentionPolicy.class.getName());
        f177369h = new FqName(Deprecated.class.getName());
        f177370i = new FqName(Documented.class.getName());
        f177371j = new FqName("java.lang.annotation.Repeatable");
        f177372k = new FqName("org.jetbrains.annotations.NotNull");
        f177373l = new FqName("org.jetbrains.annotations.Nullable");
        f177374m = new FqName("org.jetbrains.annotations.Mutable");
        f177375n = new FqName("org.jetbrains.annotations.ReadOnly");
        f177376o = new FqName("kotlin.annotations.jvm.ReadOnly");
        f177377p = new FqName("kotlin.annotations.jvm.Mutable");
        f177378q = new FqName("kotlin.jvm.PurelyImplements");
        f177379r = new FqName("kotlin.jvm.internal");
        FqName fqName2 = new FqName("kotlin.jvm.internal.SerializedIr");
        f177380s = fqName2;
        f177381t = "L" + JvmClassName.m156657c(fqName2).m156660f() + Word.TAGS_SPLITTER;
        f177382u = new FqName("kotlin.jvm.internal.EnhancedNullability");
        f177383v = new FqName("kotlin.jvm.internal.EnhancedMutability");
    }
}
