package com.kursx.smartbook.export;

import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.export.anki.DeckType;
import com.kursx.smartbook.p211db.model.EnWord;
import com.kursx.smartbook.shared.LoggerKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "", "callback", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.export.Export$toAnki$1", m151441f = "Export.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class Export$toAnki$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f109165l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f109166m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AnkiApi f109167n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FragmentActivity f109168o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ List f109169p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Export$toAnki$1(AnkiApi ankiApi, FragmentActivity fragmentActivity, List list, Continuation continuation) {
        super(2, continuation);
        this.f109167n = ankiApi;
        this.f109168o = fragmentActivity;
        this.f109169p = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Export$toAnki$1 export$toAnki$1 = new Export$toAnki$1(this.f109167n, this.f109168o, this.f109169p, continuation);
        export$toAnki$1.f109166m = obj;
        return export$toAnki$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((Export$toAnki$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnkiApi ankiApi;
        List list;
        IntrinsicsKt.m151432f();
        if (this.f109165l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Function1 function1 = (Function1) this.f109166m;
        Object objM102686s = this.f109167n.m102686s();
        AnkiApi ankiApi2 = this.f109167n;
        Throwable thM150688e = Result.m150688e(objM102686s);
        if (thM150688e != null) {
            return ankiApi2.m102680m(thM150688e);
        }
        if (Result.m150690g(objM102686s)) {
            objM102686s = null;
        }
        Intrinsics.m151741g(objM102686s);
        long jLongValue = ((Number) objM102686s).longValue();
        DeckType deckTypeM102672d = this.f109167n.m102672d();
        Long lM102678k = this.f109167n.m102678k();
        if (lM102678k == null) {
            String string = this.f109168o.getString(com.kursx.smartbook.shared.R.string.f117851r0);
            Intrinsics.m151743i(string, "getString(...)");
            return string;
        }
        long jLongValue2 = lM102678k.longValue();
        List list2 = this.f109169p;
        AnkiApi ankiApi3 = this.f109167n;
        int i3 = 0;
        for (Object obj2 : list2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            EnWord enWord = (EnWord) obj2;
            try {
                ankiApi = ankiApi3;
                list = list2;
                try {
                    ankiApi3.m102684q(jLongValue, jLongValue2, enWord.toWordCard(), enWord.toWordCard().getTags(), deckTypeM102672d);
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    String strM87090v = new Gson().m87090v(enWord.toWordCard());
                    Intrinsics.m151743i(strM87090v, "toJson(...)");
                    LoggerKt.m108355b(e, strM87090v);
                }
            } catch (IllegalArgumentException e4) {
                e = e4;
                ankiApi = ankiApi3;
                list = list2;
            }
            function1.invoke(Boxing.m151437e((i3 * 100) / list.size()));
            i3 = i4;
            ankiApi3 = ankiApi;
            list2 = list;
        }
        String string2 = this.f109168o.getString(com.kursx.smartbook.shared.R.string.f117711b7);
        Intrinsics.m151743i(string2, "getString(...)");
        return string2;
    }
}
