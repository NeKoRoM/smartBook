package kotlin.reflect.jvm.internal.impl.incremental;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LocationInfo;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;

/* JADX INFO: loaded from: classes11.dex */
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final void m153310a(LookupTracker lookupTracker, LookupLocation from, ClassDescriptor scopeOwner, Name name) {
        LocationInfo location;
        Intrinsics.m151744j(lookupTracker, "<this>");
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(scopeOwner, "scopeOwner");
        Intrinsics.m151744j(name, "name");
        if (lookupTracker == LookupTracker.DO_NOTHING.f177248a || (location = from.getLocation()) == null) {
            return;
        }
        Position position = lookupTracker.mo153314a() ? location.getPosition() : Position.f177273d.m153318a();
        String strM153313a = location.m153313a();
        String strM155643b = DescriptorUtils.m156365m(scopeOwner).m155643b();
        Intrinsics.m151743i(strM155643b, "getFqName(scopeOwner).asString()");
        ScopeKind scopeKind = ScopeKind.CLASSIFIER;
        String strM155666b = name.m155666b();
        Intrinsics.m151743i(strM155666b, "name.asString()");
        lookupTracker.mo153315b(strM153313a, position, strM155643b, scopeKind, strM155666b);
    }

    /* JADX INFO: renamed from: b */
    public static final void m153311b(LookupTracker lookupTracker, LookupLocation from, PackageFragmentDescriptor scopeOwner, Name name) {
        Intrinsics.m151744j(lookupTracker, "<this>");
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(scopeOwner, "scopeOwner");
        Intrinsics.m151744j(name, "name");
        String strM155631b = scopeOwner.mo152790d().m155631b();
        Intrinsics.m151743i(strM155631b, "scopeOwner.fqName.asString()");
        String strM155666b = name.m155666b();
        Intrinsics.m151743i(strM155666b, "name.asString()");
        m153312c(lookupTracker, from, strM155631b, strM155666b);
    }

    /* JADX INFO: renamed from: c */
    public static final void m153312c(LookupTracker lookupTracker, LookupLocation from, String packageFqName, String name) {
        LocationInfo location;
        Intrinsics.m151744j(lookupTracker, "<this>");
        Intrinsics.m151744j(from, "from");
        Intrinsics.m151744j(packageFqName, "packageFqName");
        Intrinsics.m151744j(name, "name");
        if (lookupTracker == LookupTracker.DO_NOTHING.f177248a || (location = from.getLocation()) == null) {
            return;
        }
        lookupTracker.mo153315b(location.m153313a(), lookupTracker.mo153314a() ? location.getPosition() : Position.f177273d.m153318a(), packageFqName, ScopeKind.PACKAGE, name);
    }
}
