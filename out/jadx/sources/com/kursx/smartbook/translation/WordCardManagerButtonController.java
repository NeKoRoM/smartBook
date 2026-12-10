package com.kursx.smartbook.translation;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\rJv\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00182\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a2\u0006\u0010\u001c\u001a\u00020\u000eH¦@¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "", "", "language", "bookName", "chapterName", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "wordContext", "Lcom/kursx/smartbook/shared/dto/TranslationResponse;", "translationResponse", "c", "(Ljava/lang/String;Lcom/kursx/smartbook/shared/dto/TranslationResponse;)V", "", "recolor", "text", "partOfSpeech", "Landroid/widget/ProgressBar;", "progressBar", "Landroid/widget/ImageView;", "addButton", "Landroid/view/View;", "popupAnchor", "Lkotlin/Function1;", "quickSaveCompleted", "Lkotlin/Function0;", "activityOpened", "allTranslationsButton", "", "Lcom/kursx/smartbook/shared/dto/WordCard;", "a", "(ZLjava/lang/String;Ljava/lang/String;Landroid/widget/ProgressBar;Landroid/widget/ImageView;Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface WordCardManagerButtonController {

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ Object m110181c(WordCardManagerButtonController wordCardManagerButtonController, boolean z2, String str, String str2, ProgressBar progressBar, ImageView imageView, View view, Function1 function1, Function0 function0, boolean z3, Continuation continuation, int i3, Object obj) {
            if (obj == null) {
                return wordCardManagerButtonController.mo100632a(z2, str, str2, progressBar, imageView, view, (i3 & 64) != 0 ? new Function1() { // from class: com.kursx.smartbook.translation.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WordCardManagerButtonController.DefaultImpls.m110182d((String) obj2);
                    }
                } : function1, (i3 & 128) != 0 ? new Function0() { // from class: com.kursx.smartbook.translation.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WordCardManagerButtonController.DefaultImpls.m110183e();
                    }
                } : function0, z3, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateButton");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static Unit m110182d(String it) {
            Intrinsics.m151744j(it, "it");
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static Unit m110183e() {
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo100632a(boolean z2, String str, String str2, ProgressBar progressBar, ImageView imageView, View view, Function1 function1, Function0 function0, boolean z3, Continuation continuation);

    /* JADX INFO: renamed from: b */
    void mo100633b(String language, String bookName, String chapterName);

    /* JADX INFO: renamed from: c */
    void mo100634c(String wordContext, TranslationResponse translationResponse);
}
