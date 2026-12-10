package com.kursx.smartbook.translation.picker;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.mvp.MvpView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/translation/picker/TranslationMvpView;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "Lcom/kursx/smartbook/server/ServerTranslation;", "translation", "Lcom/kursx/smartbook/entities/Direction;", "direction", "", "f", "(Lcom/kursx/smartbook/server/ServerTranslation;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface TranslationMvpView extends MvpView {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static Job m110537a(TranslationMvpView translationMvpView, Function2 longProcess, Function1 function1, boolean z2) {
            Intrinsics.m151744j(longProcess, "longProcess");
            return MvpView.DefaultImpls.m108890c(translationMvpView, longProcess, function1, z2);
        }

        /* JADX INFO: renamed from: b */
        public static void m110538b(TranslationMvpView translationMvpView, int i3) {
            MvpView.DefaultImpls.m108894g(translationMvpView, i3);
        }

        /* JADX INFO: renamed from: c */
        public static void m110539c(TranslationMvpView translationMvpView, String message) {
            Intrinsics.m151744j(message, "message");
            MvpView.DefaultImpls.m108895h(translationMvpView, message);
        }
    }

    /* JADX INFO: renamed from: f */
    Object mo110536f(ServerTranslation serverTranslation, Direction direction, Continuation continuation);
}
