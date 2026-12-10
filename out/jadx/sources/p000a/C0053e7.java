package p000a;

import android.util.Patterns;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: a.e7 */
/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class C0053e7 {

    /* JADX INFO: renamed from: a.e7$a */
    /* JADX INFO: loaded from: classes5.dex */
    @SourceDebugExtension
    public static final class a extends Lambda implements Function1<MatchResult, CharSequence> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Ref.ObjectRef f371g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.ObjectRef objectRef) {
            super(1);
            this.f371g = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            MatchResult it = (MatchResult) obj;
            Intrinsics.m151744j(it, "it");
            Ref.ObjectRef objectRef = this.f371g;
            C0223v7 c0223v7 = (C0223v7) objectRef.f175969b;
            List listR1 = CollectionsKt.m151143r1(c0223v7.f1212b);
            listR1.add(it.getValue());
            Unit unit = Unit.f175455a;
            objectRef.f175969b = C0223v7.m144a(c0223v7, null, listR1, null, 5);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C0223v7 m51a(String str) {
        IntRange intRangeMo157893d;
        IntRange intRangeMo157893d2;
        Intrinsics.m151744j(str, "<this>");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f175969b = new C0223v7(0);
        String string = Patterns.WEB_URL.toString();
        Intrinsics.m151743i(string, "WEB_URL.toString()");
        String strM157913k = new Regex(string).m157913k(str, new a(objectRef));
        while (StringsKt.m158007W(strM157913k, "<url=>", false, 2, null) && StringsKt.m158007W(strM157913k, "</url>", false, 2, null)) {
            MatchResult matchResultM157905d = Regex.m157905d(new Regex("<url=>"), strM157913k, 0, 2, null);
            Integer numValueOf = (matchResultM157905d == null || (intRangeMo157893d2 = matchResultM157905d.mo157893d()) == null) ? null : Integer.valueOf(intRangeMo157893d2.getFirst());
            Intrinsics.m151741g(numValueOf);
            int iIntValue = numValueOf.intValue();
            MatchResult matchResultM157905d2 = Regex.m157905d(new Regex("</url>"), strM157913k, 0, 2, null);
            Integer numValueOf2 = (matchResultM157905d2 == null || (intRangeMo157893d = matchResultM157905d2.mo157893d()) == null) ? null : Integer.valueOf(intRangeMo157893d.getFirst() - 6);
            Intrinsics.m151741g(numValueOf2);
            int iIntValue2 = numValueOf2.intValue();
            strM157913k = StringsKt.m157965L(StringsKt.m157965L(strM157913k, "<url=>", "", false, 4, null), "</url>", "", false, 4, null);
            C0223v7 c0223v7 = (C0223v7) objectRef.f175969b;
            List listR1 = CollectionsKt.m151143r1(c0223v7.f1213c);
            listR1.add(new C0223v7.a(iIntValue, iIntValue2));
            Unit unit = Unit.f175455a;
            objectRef.f175969b = C0223v7.m144a(c0223v7, null, null, listR1, 3);
        }
        C0223v7 c0223v7M144a = C0223v7.m144a((C0223v7) objectRef.f175969b, strM157913k, null, null, 6);
        objectRef.f175969b = c0223v7M144a;
        return c0223v7M144a;
    }
}
