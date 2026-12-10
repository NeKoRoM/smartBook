package com.kursx.smartbook.translation.p224vm;

import com.json.C13371cr;
import com.kursx.smartbook.shared.UiEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEffect;", "Lcom/kursx/smartbook/shared/UiEffect;", "<init>", "()V", "ShowAiResponse", "ShowAiError", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect$ShowAiError;", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect$ShowAiResponse;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class TranslatorEffect implements UiEffect {

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEffect$ShowAiError;", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect;", "", "e", "<init>", "(Ljava/lang/Throwable;)V", "a", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowAiError extends TranslatorEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Throwable e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowAiError(Throwable e3) {
            super(null);
            Intrinsics.m151744j(e3, "e");
            this.e = e3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Throwable getE() {
            return this.e;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorEffect$ShowAiResponse;", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect;", "", C13371cr.f99728n, "<init>", "(Ljava/lang/CharSequence;)V", "a", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowAiResponse extends TranslatorEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final CharSequence response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowAiResponse(CharSequence response) {
            super(null);
            Intrinsics.m151744j(response, "response");
            this.response = response;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CharSequence getResponse() {
            return this.response;
        }
    }

    private TranslatorEffect() {
    }

    public /* synthetic */ TranslatorEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
