package kotlin.reflect.jvm.internal.impl.name;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class CallableId {

    /* JADX INFO: renamed from: e */
    private static final Companion f178745e = new Companion(null);

    /* JADX INFO: renamed from: f */
    private static final Name f178746f;

    /* JADX INFO: renamed from: g */
    private static final FqName f178747g;

    /* JADX INFO: renamed from: a */
    private final FqName f178748a;

    /* JADX INFO: renamed from: b */
    private final FqName f178749b;

    /* JADX INFO: renamed from: c */
    private final Name f178750c;

    /* JADX INFO: renamed from: d */
    private final FqName f178751d;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Name name = SpecialNames.f178782m;
        f178746f = name;
        FqName fqNameM155630k = FqName.m155630k(name);
        Intrinsics.m151743i(fqNameM155630k, "topLevel(LOCAL_NAME)");
        f178747g = fqNameM155630k;
    }

    public CallableId(FqName packageName, FqName fqName, Name callableName, FqName fqName2) {
        Intrinsics.m151744j(packageName, "packageName");
        Intrinsics.m151744j(callableName, "callableName");
        this.f178748a = packageName;
        this.f178749b = fqName;
        this.f178750c = callableName;
        this.f178751d = fqName2;
    }

    public /* synthetic */ CallableId(FqName fqName, FqName fqName2, Name name, FqName fqName3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(fqName, fqName2, name, (i3 & 8) != 0 ? null : fqName3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CallableId(FqName packageName, Name callableName) {
        this(packageName, null, callableName, null, 8, null);
        Intrinsics.m151744j(packageName, "packageName");
        Intrinsics.m151744j(callableName, "callableName");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallableId)) {
            return false;
        }
        CallableId callableId = (CallableId) obj;
        return Intrinsics.m151739e(this.f178748a, callableId.f178748a) && Intrinsics.m151739e(this.f178749b, callableId.f178749b) && Intrinsics.m151739e(this.f178750c, callableId.f178750c) && Intrinsics.m151739e(this.f178751d, callableId.f178751d);
    }

    public int hashCode() {
        int iHashCode = this.f178748a.hashCode() * 31;
        FqName fqName = this.f178749b;
        int iHashCode2 = (((iHashCode + (fqName == null ? 0 : fqName.hashCode())) * 31) + this.f178750c.hashCode()) * 31;
        FqName fqName2 = this.f178751d;
        return iHashCode2 + (fqName2 != null ? fqName2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String strM155631b = this.f178748a.m155631b();
        Intrinsics.m151743i(strM155631b, "packageName.asString()");
        sb.append(StringsKt.m157962I(strM155631b, '.', '/', false, 4, null));
        sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        FqName fqName = this.f178749b;
        if (fqName != null) {
            sb.append(fqName);
            sb.append(".");
        }
        sb.append(this.f178750c);
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
