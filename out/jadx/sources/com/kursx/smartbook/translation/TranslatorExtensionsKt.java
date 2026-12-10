package com.kursx.smartbook.translation;

import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\u0003\"\u0015\u0010\r\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0015\u0010\u000f\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0010"}, m150671d2 = {"Lcom/kursx/smartbook/entities/Translator;", "", "g", "(Lcom/kursx/smartbook/entities/Translator;)Z", "f", "e", "Lcom/kursx/smartbook/entities/TextTranslator;", "c", "(Lcom/kursx/smartbook/entities/TextTranslator;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/entities/Translator;)I", "nameRes", "a", "logo", "translation_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslatorExtensionsKt {

    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f120103a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f120104b;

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
                iArr[WordTranslator.ChatGpt.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WordTranslator.GoogleWord.ordinal()] = 5;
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
            f120103a = iArr;
            int[] iArr2 = new int[TextTranslator.values().length];
            try {
                iArr2[TextTranslator.YandexText.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TextTranslator.GoogleText.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TextTranslator.Text.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[TextTranslator.ChatGpt.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[TextTranslator.Deep.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[TextTranslator.DeepL.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[TextTranslator.Microsoft.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[TextTranslator.Nlp.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[TextTranslator.Papago.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[TextTranslator.Offline.ordinal()] = 10;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[TextTranslator.Gemini.ordinal()] = 11;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[TextTranslator.Meta.ordinal()] = 12;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[TextTranslator.Mistral.ordinal()] = 13;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[TextTranslator.Claude.ordinal()] = 14;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[TextTranslator.OpenRouter.ordinal()] = 15;
            } catch (NoSuchFieldError unused24) {
            }
            f120104b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m110172a(Translator translator) {
        Intrinsics.m151744j(translator, "<this>");
        if (translator instanceof WordTranslator) {
            switch (WhenMappings.f120103a[((WordTranslator) translator).ordinal()]) {
                case 1:
                    return R.drawable.f119738j;
                case 2:
                    return com.kursx.smartbook.res.R.drawable.f114237R;
                case 3:
                    return com.kursx.smartbook.res.R.drawable.f114236Q;
                case 4:
                    return com.kursx.smartbook.res.R.drawable.f114232M;
                case 5:
                    return com.kursx.smartbook.res.R.drawable.f114233N;
                case 6:
                    return R.drawable.f119734f;
                case 7:
                    return R.drawable.f119735g;
                case 8:
                    return R.drawable.f119736h;
                case 9:
                    return R.drawable.f119732d;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (!(translator instanceof TextTranslator)) {
            throw new IllegalArgumentException();
        }
        switch (WhenMappings.f120104b[((TextTranslator) translator).ordinal()]) {
            case 1:
                return R.drawable.f119738j;
            case 2:
                return com.kursx.smartbook.res.R.drawable.f114233N;
            case 3:
                return com.kursx.smartbook.res.R.drawable.f114231L;
            case 4:
                return com.kursx.smartbook.res.R.drawable.f114232M;
            case 5:
                return R.mipmap.f119862a;
            case 6:
                return R.drawable.f119733e;
            case 7:
                return com.kursx.smartbook.res.R.drawable.f114234O;
            case 8:
                return R.mipmap.f119863b;
            case 9:
                return com.kursx.smartbook.res.R.drawable.f114264x;
            case 10:
                return com.kursx.smartbook.res.R.drawable.f114235P;
            case 11:
                return R.drawable.f119734f;
            case 12:
                return R.drawable.f119735g;
            case 13:
                return R.drawable.f119736h;
            case 14:
                return R.drawable.f119732d;
            case 15:
                return R.drawable.f119737i;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final int m110173b(Translator translator) {
        Intrinsics.m151744j(translator, "<this>");
        if (translator instanceof WordTranslator) {
            switch (WhenMappings.f120103a[((WordTranslator) translator).ordinal()]) {
                case 1:
                    return com.kursx.smartbook.shared.R.string.f117702a8;
                case 2:
                    return com.kursx.smartbook.shared.R.string.f117618R5;
                case 3:
                    return com.kursx.smartbook.shared.R.string.f117719c5;
                case 4:
                    return com.kursx.smartbook.shared.R.string.f117648V;
                case 5:
                    return com.kursx.smartbook.shared.R.string.f117753g1;
                case 6:
                    return com.kursx.smartbook.shared.R.string.f117735e1;
                case 7:
                    return com.kursx.smartbook.shared.R.string.f117482C4;
                case 8:
                    return com.kursx.smartbook.shared.R.string.f117500E4;
                case 9:
                    return com.kursx.smartbook.shared.R.string.f117704b0;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (!(translator instanceof TextTranslator)) {
            throw new IllegalArgumentException();
        }
        switch (WhenMappings.f120104b[((TextTranslator) translator).ordinal()]) {
            case 1:
                return com.kursx.smartbook.shared.R.string.f117702a8;
            case 2:
                return com.kursx.smartbook.shared.R.string.f117753g1;
            case 3:
                return com.kursx.smartbook.shared.R.string.f117878u0;
            case 4:
                return com.kursx.smartbook.shared.R.string.f117648V;
            case 5:
                return com.kursx.smartbook.shared.R.string.f117860s0;
            case 6:
                return com.kursx.smartbook.shared.R.string.f117869t0;
            case 7:
                return com.kursx.smartbook.shared.R.string.f117491D4;
            case 8:
                return com.kursx.smartbook.shared.R.string.f117545J4;
            case 9:
                return com.kursx.smartbook.shared.R.string.f117739e5;
            case 10:
                return com.kursx.smartbook.shared.R.string.f117599P4;
            case 11:
                return com.kursx.smartbook.shared.R.string.f117735e1;
            case 12:
                return com.kursx.smartbook.shared.R.string.f117482C4;
            case 13:
                return com.kursx.smartbook.shared.R.string.f117500E4;
            case 14:
                return com.kursx.smartbook.shared.R.string.f117704b0;
            case 15:
                return com.kursx.smartbook.shared.R.string.f117662W4;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m110174c(TextTranslator textTranslator) {
        return CollectionsKt.m151126j0(Translator.INSTANCE.m102629c(), textTranslator);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m110175d(Translator translator) {
        Translator.Companion companion = Translator.INSTANCE;
        return CollectionsKt.m151126j0(companion.m102629c(), translator) || CollectionsKt.m151126j0(companion.m102630d(), translator);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m110176e(Translator translator) {
        return translator == WordTranslator.Claude || translator == TextTranslator.Claude;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m110177f(Translator translator) {
        return translator == WordTranslator.Gemini || translator == TextTranslator.Gemini;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m110178g(Translator translator) {
        return translator == WordTranslator.ChatGpt || translator == TextTranslator.ChatGpt;
    }
}
