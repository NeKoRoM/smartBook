package kotlin.reflect;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u001e\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00180\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u001e\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\u001f\u001a\u0004\u0018\u00018\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR \u0010&\u001a\b\u0012\u0004\u0012\u00020!0 8&X§\u0004¢\u0006\f\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R(\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00000 8&X§\u0004¢\u0006\f\u0012\u0004\b(\u0010%\u001a\u0004\b'\u0010#R\u001a\u0010-\u001a\u00020\u00078&X§\u0004¢\u0006\f\u0012\u0004\b,\u0010%\u001a\u0004\b*\u0010+R\u001a\u00100\u001a\u00020\u00078&X§\u0004¢\u0006\f\u0012\u0004\b/\u0010%\u001a\u0004\b.\u0010+¨\u00061"}, m150671d2 = {"Lkotlin/reflect/KClass;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KDeclarationContainer;", "Lkotlin/reflect/KAnnotatedElement;", "Lkotlin/reflect/KClassifier;", "value", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "I", "()Ljava/lang/String;", "simpleName", "u", "qualifiedName", "", "Lkotlin/reflect/KCallable;", "o", "()Ljava/util/Collection;", "members", "Lkotlin/reflect/KFunction;", "g", "constructors", "x", "nestedClasses", "A", "()Ljava/lang/Object;", "objectInstance", "", "Lkotlin/reflect/KType;", "i", "()Ljava/util/List;", "getSupertypes$annotations", "()V", "supertypes", C13832nb.f102296q, "getSealedSubclasses$annotations", "sealedSubclasses", "C", "()Z", "isCompanion$annotations", "isCompanion", "t", "isValue$annotations", "isValue", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface KClass<T> extends KDeclarationContainer, KAnnotatedElement, KClassifier {

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: A */
    Object mo151711A();

    /* JADX INFO: renamed from: C */
    boolean mo151712C();

    /* JADX INFO: renamed from: G */
    boolean mo151713G(Object value);

    /* JADX INFO: renamed from: I */
    String mo151714I();

    /* JADX INFO: renamed from: g */
    Collection mo151715g();

    int hashCode();

    /* JADX INFO: renamed from: i */
    List mo151716i();

    /* JADX INFO: renamed from: n */
    List mo151717n();

    @Override // kotlin.reflect.KDeclarationContainer
    /* JADX INFO: renamed from: o */
    Collection mo151718o();

    /* JADX INFO: renamed from: t */
    boolean mo151719t();

    /* JADX INFO: renamed from: u */
    String mo151720u();

    /* JADX INFO: renamed from: x */
    Collection mo151721x();
}
