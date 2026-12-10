package com.kursx.smartbook.cards;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl$updateButton$2", m151441f = "WordCardManagerButtonControllerImpl.kt", m151442l = {IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 152}, m151443m = "invokeSuspend")
final class WordCardManagerButtonControllerImpl$updateButton$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends WordCard>>, Object> {

    /* JADX INFO: renamed from: l */
    Object f106440l;

    /* JADX INFO: renamed from: m */
    Object f106441m;

    /* JADX INFO: renamed from: n */
    int f106442n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f106443o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ WordCardManagerButtonControllerImpl f106444p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f106445q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ImageView f106446r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ boolean f106447s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ View f106448t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ boolean f106449u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ Function0 f106450v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ ProgressBar f106451w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ Function1 f106452x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordCardManagerButtonControllerImpl$updateButton$2(String str, WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl, String str2, ImageView imageView, boolean z2, View view, boolean z3, Function0 function0, ProgressBar progressBar, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f106443o = str;
        this.f106444p = wordCardManagerButtonControllerImpl;
        this.f106445q = str2;
        this.f106446r = imageView;
        this.f106447s = z2;
        this.f106448t = view;
        this.f106449u = z3;
        this.f106450v = function0;
        this.f106451w = progressBar;
        this.f106452x = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m100637k(Ref.ObjectRef objectRef, WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl, boolean z2, String str, String str2, View view, boolean z3, Function0 function0, ImageView imageView, ProgressBar progressBar, Function1 function1, View view2) {
        if (!((Collection) objectRef.f175969b).isEmpty()) {
            wordCardManagerButtonControllerImpl.m100631z(z2, (List) objectRef.f175969b, str, str2, view, z3, function0);
            return true;
        }
        ViewExtensionsKt.m108796q(imageView);
        ViewExtensionsKt.m108797r(progressBar);
        BuildersKt__Builders_commonKt.m158294d(wordCardManagerButtonControllerImpl.coroutineScope, Dispatchers.m158455c(), null, new WordCardManagerButtonControllerImpl$updateButton$2$1$1(wordCardManagerButtonControllerImpl, str, progressBar, imageView, objectRef, function1, str2, null), 2, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m100638o(Ref.ObjectRef objectRef, WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl, boolean z2, String str, String str2, View view, boolean z3, Function0 function0, View view2) {
        if (!((Collection) objectRef.f175969b).isEmpty()) {
            wordCardManagerButtonControllerImpl.m100631z(z2, (List) objectRef.f175969b, str, str2, view, z3, function0);
            return;
        }
        if (wordCardManagerButtonControllerImpl.translationResponse != null) {
            wordCardManagerButtonControllerImpl.activity.startActivity(new CardCreatorContract(false).mo417a(wordCardManagerButtonControllerImpl.activity, (CardCreatorContractDto) wordCardManagerButtonControllerImpl.creatingDto.invoke(str, str2, Boolean.valueOf(z3))));
        } else {
            wordCardManagerButtonControllerImpl.m100608E(str);
        }
        function0.invoke();
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordCardManagerButtonControllerImpl$updateButton$2(this.f106443o, this.f106444p, this.f106445q, this.f106446r, this.f106447s, this.f106448t, this.f106449u, this.f106450v, this.f106451w, this.f106452x, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordCardManagerButtonControllerImpl$updateButton$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        List listR;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f106442n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            if (this.f106443o == null) {
                WordsRepository wordsRepository = this.f106444p.wordsRepository;
                String str = this.f106444p.language;
                String str2 = this.f106445q;
                this.f106440l = objectRef3;
                this.f106441m = objectRef3;
                this.f106442n = 1;
                Object objMo101658g = wordsRepository.mo101658g(str, str2, this);
                if (objMo101658g == objF) {
                    return objF;
                }
                objectRef = objectRef3;
                obj = objMo101658g;
                objectRef2 = objectRef;
                listR = (List) obj;
            } else {
                WordsRepository wordsRepository2 = this.f106444p.wordsRepository;
                String str3 = this.f106444p.language;
                String str4 = this.f106445q;
                int iM108734f = ExtensionsKt.m108734f(StringUtil.f107087a, this.f106444p.context, this.f106445q, this.f106443o);
                this.f106440l = objectRef3;
                this.f106441m = objectRef3;
                this.f106442n = 2;
                Object objMo101659h = wordsRepository2.mo101659h(str3, str4, iM108734f, this);
                if (objMo101659h == objF) {
                    return objF;
                }
                objectRef = objectRef3;
                obj = objMo101659h;
                objectRef2 = objectRef;
                listR = CollectionsKt.m151046r(obj);
            }
        } else if (i3 == 1) {
            objectRef = (Ref.ObjectRef) this.f106441m;
            objectRef2 = (Ref.ObjectRef) this.f106440l;
            ResultKt.m150695b(obj);
            listR = (List) obj;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) this.f106441m;
            objectRef2 = (Ref.ObjectRef) this.f106440l;
            ResultKt.m150695b(obj);
            listR = CollectionsKt.m151046r(obj);
        }
        final Ref.ObjectRef objectRef4 = objectRef2;
        objectRef.f175969b = listR;
        this.f106444p.m100604A(this.f106446r, (List) objectRef4.f175969b);
        final ImageView imageView = this.f106446r;
        final WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl = this.f106444p;
        final boolean z2 = this.f106447s;
        final String str5 = this.f106445q;
        final String str6 = this.f106443o;
        final View view = this.f106448t;
        final boolean z3 = this.f106449u;
        final Function0 function0 = this.f106450v;
        final ProgressBar progressBar = this.f106451w;
        final Function1 function1 = this.f106452x;
        imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.cards.j
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return WordCardManagerButtonControllerImpl$updateButton$2.m100637k(objectRef4, wordCardManagerButtonControllerImpl, z2, str5, str6, view, z3, function0, imageView, progressBar, function1, view2);
            }
        });
        ImageView imageView2 = this.f106446r;
        final WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl2 = this.f106444p;
        final boolean z4 = this.f106447s;
        final String str7 = this.f106445q;
        final String str8 = this.f106443o;
        final View view2 = this.f106448t;
        final boolean z5 = this.f106449u;
        final Function0 function2 = this.f106450v;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.cards.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                WordCardManagerButtonControllerImpl$updateButton$2.m100638o(objectRef4, wordCardManagerButtonControllerImpl2, z4, str7, str8, view2, z5, function2, view3);
            }
        });
        return objectRef4.f175969b;
    }
}
