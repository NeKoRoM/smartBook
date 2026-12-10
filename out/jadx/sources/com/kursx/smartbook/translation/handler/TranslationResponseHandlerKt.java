package com.kursx.smartbook.translation.handler;

import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/entities/Translator;", "Lcom/kursx/smartbook/translation/handler/TranslationResponseHandler;", "a", "(Lcom/kursx/smartbook/entities/Translator;)Lcom/kursx/smartbook/translation/handler/TranslationResponseHandler;", "translation_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslationResponseHandlerKt {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f120447a;

        static {
            int[] iArr = new int[WordTranslator.values().length];
            try {
                iArr[WordTranslator.YandexWord.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordTranslator.Reverso.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordTranslator.Oxford.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WordTranslator.GoogleWord.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WordTranslator.ChatGpt.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WordTranslator.Gemini.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WordTranslator.Meta.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[WordTranslator.Mistral.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[WordTranslator.Claude.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f120447a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final TranslationResponseHandler m110472a(Translator translator) {
        Intrinsics.m151744j(translator, "<this>");
        if (!(translator instanceof WordTranslator)) {
            if (translator == TextTranslator.YandexText) {
                return new YandexTextResponseHandler();
            }
            if (translator == TextTranslator.GoogleText) {
                return new GoogleResponseHandler();
            }
            return translator == TextTranslator.DeepL ? new DeeplResponseHandler() : new TextResponseHandler();
        }
        switch (WhenMappings.f120447a[((WordTranslator) translator).ordinal()]) {
            case 1:
                return new YandexWordResponseHandler();
            case 2:
                return new ReversoResponseHandler();
            case 3:
                return new OxfordResponseHandler();
            case 4:
                return new GoogleWordResponseHandler();
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return new AiResponseHandler();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
