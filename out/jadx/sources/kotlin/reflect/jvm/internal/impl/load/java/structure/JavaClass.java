package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes.dex */
public interface JavaClass extends JavaClassifier, JavaModifierListOwner, JavaTypeParameterListOwner {
    /* JADX INFO: renamed from: A */
    LightClassOriginKind mo153244A();

    /* JADX INFO: renamed from: D */
    Collection mo153245D();

    /* JADX INFO: renamed from: E */
    boolean mo153246E();

    /* JADX INFO: renamed from: F */
    boolean mo153247F();

    /* JADX INFO: renamed from: I */
    boolean mo153248I();

    /* JADX INFO: renamed from: J */
    boolean mo153249J();

    /* JADX INFO: renamed from: M */
    boolean mo153250M();

    /* JADX INFO: renamed from: d */
    FqName mo153257d();

    /* JADX INFO: renamed from: g */
    Collection mo153258g();

    Collection getFields();

    /* JADX INFO: renamed from: i */
    Collection mo153259i();

    /* JADX INFO: renamed from: m */
    JavaClass mo153261m();

    /* JADX INFO: renamed from: o */
    boolean mo153262o();

    /* JADX INFO: renamed from: t */
    Collection mo153263t();

    /* JADX INFO: renamed from: u */
    Collection mo153264u();

    /* JADX INFO: renamed from: v */
    Collection mo153265v();
}
