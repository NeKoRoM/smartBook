package com.kursx.smartbook.reader.holder;

import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.reader.NarratorMode;
import com.kursx.smartbook.reader.controllers.SpeakingPosition;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder$special$$inlined$launchAndCollect$default$1", m151441f = "ParagraphHolder.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class ParagraphHolder$special$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113486l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f113487m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f113488n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ParagraphHolder f113489o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParagraphHolder$special$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, ParagraphHolder paragraphHolder) {
        super(2, continuation);
        this.f113488n = flow;
        this.f113489o = paragraphHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ParagraphHolder$special$$inlined$launchAndCollect$default$1 paragraphHolder$special$$inlined$launchAndCollect$default$1 = new ParagraphHolder$special$$inlined$launchAndCollect$default$1(this.f113488n, continuation, this.f113489o);
        paragraphHolder$special$$inlined$launchAndCollect$default$1.f113487m = obj;
        return paragraphHolder$special$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParagraphHolder$special$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113486l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f113487m;
            Flow flow = this.f113488n;
            final ParagraphHolder paragraphHolder = this.f113489o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder$special$$inlined$launchAndCollect$default$1.1
                /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean zAfter;
                    boolean z2;
                    String subscriptionEnd;
                    String email;
                    SpeakingPosition speakingPosition = (SpeakingPosition) obj2;
                    Integer numM108801v = ViewExtensionsKt.m108801v(paragraphHolder);
                    if (numM108801v != null) {
                        int iIntValue = numM108801v.intValue();
                        if ((speakingPosition != null ? Boxing.m151437e(speakingPosition.getPosition()) : null) != null && iIntValue == speakingPosition.getAbsolutePosition()) {
                            paragraphHolder.getAdapter().m105227i(speakingPosition.getPosition());
                            if (!paragraphHolder.m105503p0()) {
                                PurchasesChecker purchasesChecker = paragraphHolder.settings.getPurchasesChecker();
                                Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                UserDto userDto = (UserDto) profile.getUser().getValue();
                                if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                                    zAfter = false;
                                } else {
                                    try {
                                        zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                                    } catch (NumberFormatException e3) {
                                        UserDto userDto2 = (UserDto) profile.getUser().getValue();
                                        if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                                            email = "email";
                                        }
                                        LoggerKt.m108355b(e3, email);
                                        zAfter = false;
                                    }
                                }
                                if (!zAfter) {
                                    final Product product = Product.SUBSCRIPTION;
                                    final EncrDataImpl secretPrefs = purchasesChecker.getSecretPrefs();
                                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder$_init_$lambda$4$$inlined$isSubscribed$1
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                                            return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker)).booleanValue()) {
                                        final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                                        final EncrDataImpl secretPrefs2 = purchasesChecker.getSecretPrefs();
                                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder$_init_$lambda$4$$inlined$isSubscribed$2
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                                return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                                            }
                                        }.invoke(purchasesChecker)).booleanValue()) {
                                            final Product product3 = Product.YEAR_SUBSCRIPTION;
                                            final EncrDataImpl secretPrefs3 = purchasesChecker.getSecretPrefs();
                                            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder$_init_$lambda$4$$inlined$isSubscribed$3
                                                @Override // kotlin.jvm.functions.Function1
                                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                                    return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                                                }
                                            }.invoke(purchasesChecker)).booleanValue()) {
                                                final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                                final EncrDataImpl secretPrefs4 = purchasesChecker.getSecretPrefs();
                                                z2 = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder$_init_$lambda$4$$inlined$isSubscribed$4
                                                    @Override // kotlin.jvm.functions.Function1
                                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                                        return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                                                    }
                                                }.invoke(purchasesChecker)).booleanValue();
                                            }
                                        }
                                    }
                                }
                                if (z2 && paragraphHolder.pronunciationPreferences.m104972c() && !Intrinsics.m151739e(paragraphHolder.pronunciationPreferences.m104979m(), NarratorMode.Source.getValue())) {
                                    try {
                                        paragraphHolder.m105511w0(speakingPosition.getPosition(), paragraphHolder.getAdapter().getItem(speakingPosition.getPosition()), true);
                                    } catch (IndexOutOfBoundsException e4) {
                                        ChapterModel chapterModel = paragraphHolder.getReaderUIState().getChapterModel();
                                        LoggerKt.m108355b(e4, chapterModel.getBookEntity().getFilename() + "_" + chapterModel.getBookmark().getChapterPath());
                                    }
                                }
                            }
                        }
                        ParagraphHolder paragraphHolder2 = paragraphHolder;
                        paragraphHolder2.m105489T(ViewExtensionsKt.m108801v(paragraphHolder2), speakingPosition);
                    }
                    return Unit.f175455a;
                }
            };
            this.f113486l = 1;
            if (flow.collect(flowCollector, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
