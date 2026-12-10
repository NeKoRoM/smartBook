package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
public final class Checks {

    /* JADX INFO: renamed from: a */
    private final Name f180120a;

    /* JADX INFO: renamed from: b */
    private final Regex f180121b;

    /* JADX INFO: renamed from: c */
    private final Collection f180122c;

    /* JADX INFO: renamed from: d */
    private final Function1 f180123d;

    /* JADX INFO: renamed from: e */
    private final Check[] f180124e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Collection nameList, Check[] checks, Function1 additionalChecks) {
        this((Name) null, (Regex) null, nameList, additionalChecks, (Check[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.m151744j(nameList, "nameList");
        Intrinsics.m151744j(checks, "checks");
        Intrinsics.m151744j(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ Checks(Collection collection, Check[] checkArr, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(collection, checkArr, (i3 & 4) != 0 ? new Function1() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke(FunctionDescriptor functionDescriptor) {
                Intrinsics.m151744j(functionDescriptor, "$this$null");
                return null;
            }
        } : function1);
    }

    private Checks(Name name, Regex regex, Collection collection, Function1 function1, Check... checkArr) {
        this.f180120a = name;
        this.f180121b = regex;
        this.f180122c = collection;
        this.f180123d = function1;
        this.f180124e = checkArr;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Name name, Check[] checks, Function1 additionalChecks) {
        this(name, (Regex) null, (Collection) null, additionalChecks, (Check[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(checks, "checks");
        Intrinsics.m151744j(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ Checks(Name name, Check[] checkArr, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(name, checkArr, (i3 & 4) != 0 ? new Function1() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke(FunctionDescriptor functionDescriptor) {
                Intrinsics.m151744j(functionDescriptor, "$this$null");
                return null;
            }
        } : function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Checks(Regex regex, Check[] checks, Function1 additionalChecks) {
        this((Name) null, regex, (Collection) null, additionalChecks, (Check[]) Arrays.copyOf(checks, checks.length));
        Intrinsics.m151744j(regex, "regex");
        Intrinsics.m151744j(checks, "checks");
        Intrinsics.m151744j(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ Checks(Regex regex, Check[] checkArr, Function1 function1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(regex, checkArr, (i3 & 4) != 0 ? new Function1() { // from class: kotlin.reflect.jvm.internal.impl.util.Checks.3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke(FunctionDescriptor functionDescriptor) {
                Intrinsics.m151744j(functionDescriptor, "$this$null");
                return null;
            }
        } : function1);
    }

    /* JADX INFO: renamed from: a */
    public final CheckResult m157662a(FunctionDescriptor functionDescriptor) {
        Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
        for (Check check : this.f180124e) {
            String strMo157658a = check.mo157658a(functionDescriptor);
            if (strMo157658a != null) {
                return new CheckResult.IllegalSignature(strMo157658a);
            }
        }
        String str = (String) this.f180123d.invoke(functionDescriptor);
        return str != null ? new CheckResult.IllegalSignature(str) : CheckResult.SuccessCheck.f180119b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m157663b(FunctionDescriptor functionDescriptor) {
        Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
        if (this.f180120a != null && !Intrinsics.m151739e(functionDescriptor.getName(), this.f180120a)) {
            return false;
        }
        if (this.f180121b != null) {
            String strM155666b = functionDescriptor.getName().m155666b();
            Intrinsics.m151743i(strM155666b, "functionDescriptor.name.asString()");
            if (!this.f180121b.m157911i(strM155666b)) {
                return false;
            }
        }
        Collection collection = this.f180122c;
        return collection == null || collection.contains(functionDescriptor.getName());
    }
}
