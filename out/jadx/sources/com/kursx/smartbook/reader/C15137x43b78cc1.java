package com.kursx.smartbook.reader;

import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.drive.DriveFile;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.controllers.ReaderViewController;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import com.kursx.smartbook.reader.tutors.TutorsViewController;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.routing.Router;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.reader.ReaderActivity$observeEffects$$inlined$launchAndCollect$default$1 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$observeEffects$$inlined$launchAndCollect$default$1", m151441f = "ReaderActivity.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class C15137x43b78cc1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112904l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f112905m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f112906n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReaderActivity f112907o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15137x43b78cc1(Flow flow, Continuation continuation, ReaderActivity readerActivity) {
        super(2, continuation);
        this.f112906n = flow;
        this.f112907o = readerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15137x43b78cc1 c15137x43b78cc1 = new C15137x43b78cc1(this.f112906n, continuation, this.f112907o);
        c15137x43b78cc1.f112905m = obj;
        return c15137x43b78cc1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15137x43b78cc1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112904l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f112905m;
            Flow flow = this.f112906n;
            final ReaderActivity readerActivity = this.f112907o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.reader.ReaderActivity$observeEffects$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ParagraphConfigurator paragraphConfigurator;
                    RecyclerView pager;
                    ReaderViewModel.ReaderVMEffect readerVMEffect = (ReaderViewModel.ReaderVMEffect) obj2;
                    if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.ScrollToPosition) {
                        ReaderViewController viewController = readerActivity.getViewController();
                        if (viewController != null) {
                            viewController.m105325D0(((ReaderViewModel.ReaderVMEffect.ScrollToPosition) readerVMEffect).getCom.ironsource.v8.h.L java.lang.String());
                        }
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.EnableKeepScreenOn) {
                        readerActivity.getWindow().addFlags(128);
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.DisableKeepScreenOn) {
                        readerActivity.getWindow().clearFlags(128);
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.HideTranslationLayout) {
                        readerActivity.m105118o1();
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.NextChapter) {
                        readerActivity.m105092x1(((ReaderViewModel.ReaderVMEffect.NextChapter) readerVMEffect).getChapterModel());
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.PrevChapter) {
                        readerActivity.m105094y1(((ReaderViewModel.ReaderVMEffect.PrevChapter) readerVMEffect).getChapterModel());
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.HideBookmark) {
                        readerActivity.m105077m1(((ReaderViewModel.ReaderVMEffect.HideBookmark) readerVMEffect).getCom.ironsource.v8.h.L java.lang.String());
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.ShowBookmark) {
                        readerActivity.m105054D1(((ReaderViewModel.ReaderVMEffect.ShowBookmark) readerVMEffect).getCom.ironsource.v8.h.L java.lang.String());
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.ShowErrorDialog) {
                        readerActivity.m105057F1((ReaderViewModel.ReaderVMEffect.ShowErrorDialog) readerVMEffect);
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.TranslateText) {
                        ReaderViewModel.ReaderVMEffect.TranslateText translateText = (ReaderViewModel.ReaderVMEffect.TranslateText) readerVMEffect;
                        readerActivity.m105069L1(translateText.getText(), translateText.getContext(), translateText.getIsWord());
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.RedrawText) {
                        readerActivity.m105052C1(((ReaderViewModel.ReaderVMEffect.RedrawText) readerVMEffect).getCom.ironsource.v8.h.L java.lang.String());
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.RefreshHoldersWithWord) {
                        ReaderViewController viewController2 = readerActivity.getViewController();
                        if (viewController2 != null) {
                            viewController2.m105343y0(((ReaderViewModel.ReaderVMEffect.RefreshHoldersWithWord) readerVMEffect).getWord());
                        }
                    } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.HideLoadingDialog) {
                        readerActivity.m105078n1();
                    } else {
                        if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.ShowBitmap) {
                            ImageActivity.INSTANCE.m105043c(((ReaderViewModel.ReaderVMEffect.ShowBitmap) readerVMEffect).getBitmap());
                            Router routerM105111d1 = readerActivity.m105111d1();
                            Intent intent = new Intent(readerActivity, (Class<?>) ImageActivity.class);
                            intent.setFlags(DriveFile.MODE_READ_ONLY);
                            Router.DefaultImpls.m108937f(routerM105111d1, intent, false, 2, null);
                        } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.ShowFileImage) {
                            Router routerM105111d2 = readerActivity.m105111d1();
                            Intent intentPutExtra = new Intent(readerActivity, (Class<?>) ImageActivity.class).putExtra("output", ((ReaderViewModel.ReaderVMEffect.ShowFileImage) readerVMEffect).getCom.ironsource.v8.h.b java.lang.String().getAbsolutePath());
                            intentPutExtra.setFlags(DriveFile.MODE_READ_ONLY);
                            Intrinsics.m151743i(intentPutExtra, "apply(...)");
                            Router.DefaultImpls.m108937f(routerM105111d2, intentPutExtra, false, 2, null);
                        } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.ShowBinary) {
                            ImageActivity.INSTANCE.m105042b(((ReaderViewModel.ReaderVMEffect.ShowBinary) readerVMEffect).getIo.appmetrica.analytics.BuildConfig.SDK_DEPENDENCY java.lang.String());
                            Router routerM105111d3 = readerActivity.m105111d1();
                            Intent intent2 = new Intent(readerActivity, (Class<?>) ImageActivity.class);
                            intent2.setFlags(DriveFile.MODE_READ_ONLY);
                            Router.DefaultImpls.m108937f(routerM105111d3, intent2, false, 2, null);
                        } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.RefreshKnownColors) {
                            ReaderViewController viewController3 = readerActivity.getViewController();
                            RecyclerView.Adapter adapter = (viewController3 == null || (pager = viewController3.getPager()) == null) ? null : pager.getAdapter();
                            ReaderAdapter readerAdapter = adapter instanceof ReaderAdapter ? (ReaderAdapter) adapter : null;
                            if (readerAdapter != null && (paragraphConfigurator = readerAdapter.getParagraphConfigurator()) != null) {
                                paragraphConfigurator.m105467w(((ReaderViewModel.ReaderVMEffect.RefreshKnownColors) readerVMEffect).getColor());
                            }
                        } else if (readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.ShowBottomSheetSwipeAnimation) {
                            ReaderViewController viewController4 = readerActivity.getViewController();
                            if (viewController4 != null) {
                                viewController4.m105328H0(((ReaderViewModel.ReaderVMEffect.ShowBottomSheetSwipeAnimation) readerVMEffect).getCom.ironsource.if.k java.lang.String());
                            }
                        } else {
                            if (!(readerVMEffect instanceof ReaderViewModel.ReaderVMEffect.ShowTutors)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ReaderActivity readerActivity2 = readerActivity;
                            TutorsViewController tutorsViewController = new TutorsViewController(readerActivity2, readerActivity2.m105107a1(), readerActivity.m105109c1(), readerActivity.m105108b1());
                            try {
                                tutorsViewController.m105931i();
                            } catch (Throwable th) {
                                LoggerKt.m108355b(th, "TutorsViewController " + tutorsViewController.m105929g());
                            }
                        }
                    }
                    return Unit.f175455a;
                }
            };
            this.f112904l = 1;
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
