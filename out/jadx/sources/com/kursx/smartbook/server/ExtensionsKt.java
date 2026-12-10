package com.kursx.smartbook.server;

import com.json.C13371cr;
import com.json.C14170v8;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.OfflineTranslationEntity;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.languages.DeepLangs;
import com.kursx.smartbook.server.languages.DeeplLanguages;
import com.kursx.smartbook.server.languages.DefaultLanguagesSupport;
import com.kursx.smartbook.server.languages.GoogleLangs;
import com.kursx.smartbook.server.languages.GoogleOfflineLanguages;
import com.kursx.smartbook.server.languages.MicrosoftLangs;
import com.kursx.smartbook.server.languages.NLPLangs;
import com.kursx.smartbook.server.oxford.OxfordLanguages;
import com.kursx.smartbook.server.reverso.ReversoLanguages;
import com.kursx.smartbook.server.text.PapagoLanguageSupport;
import com.kursx.smartbook.server.text.SynchronousLanguagesSupport;
import com.kursx.smartbook.server.yandex.YandexTextLangs;
import com.kursx.smartbook.server.yandex.YandexWordLanguages;
import com.kursx.smartbook.shared.LanguagesSupport;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a4\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u0001*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;", "", "text", "Lcom/kursx/smartbook/entities/Translator;", "translator", "Lcom/kursx/smartbook/entities/Direction;", "direction", C13371cr.f99728n, "", "a", "(Lcom/kursx/smartbook/database/repository/OfflineTranslationRepository;Ljava/lang/String;Lcom/kursx/smartbook/entities/Translator;Lcom/kursx/smartbook/entities/Direction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/ResponseBody;", "Ljava/io/File;", C14170v8.h.f104164b, "Lkotlin/Function1;", "", "downloadHandler", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lokhttp3/ResponseBody;Ljava/io/File;Lkotlin/jvm/functions/Function1;)Z", "Lretrofit2/HttpException;", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "c", "(Lretrofit2/HttpException;Lcom/kursx/smartbook/shared/StringResource;)Ljava/lang/String;", "Lcom/kursx/smartbook/shared/LanguagesSupport;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/entities/Translator;)Lcom/kursx/smartbook/shared/LanguagesSupport;", "languagesSupport", "server_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ExtensionsKt {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f114472a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f114473b;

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
            f114472a = iArr;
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
            f114473b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m106054a(OfflineTranslationRepository offlineTranslationRepository, String str, Translator translator, Direction direction, String str2, Continuation continuation) {
        Object objM101316c = offlineTranslationRepository.m101316c(new OfflineTranslationEntity(StringExtensionsKt.m108765d(str), translator.getId(), direction.getValue(), str2, 0, 16, null), continuation);
        return objM101316c == IntrinsicsKt.m151432f() ? objM101316c : Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public static final LanguagesSupport m106055b(Translator translator) {
        Intrinsics.m151744j(translator, "<this>");
        if (translator instanceof WordTranslator) {
            switch (WhenMappings.f114472a[((WordTranslator) translator).ordinal()]) {
                case 1:
                    return new YandexWordLanguages();
                case 2:
                    return new ReversoLanguages();
                case 3:
                    return new OxfordLanguages();
                case 4:
                    return DefaultLanguagesSupport.f114849a;
                case 5:
                    return new SynchronousLanguagesSupport(GoogleLangs.f114852a.m106365a());
                case 6:
                    return DefaultLanguagesSupport.f114849a;
                case 7:
                    return DefaultLanguagesSupport.f114849a;
                case 8:
                    return DefaultLanguagesSupport.f114849a;
                case 9:
                    return DefaultLanguagesSupport.f114849a;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (!(translator instanceof TextTranslator)) {
            throw new IllegalArgumentException("Unknown translator type");
        }
        switch (WhenMappings.f114473b[((TextTranslator) translator).ordinal()]) {
            case 1:
                return new SynchronousLanguagesSupport(YandexTextLangs.f115174a.m106600a());
            case 2:
                return new SynchronousLanguagesSupport(GoogleLangs.f114852a.m106365a());
            case 3:
                return DefaultLanguagesSupport.f114849a;
            case 4:
                return DefaultLanguagesSupport.f114849a;
            case 5:
                return new SynchronousLanguagesSupport(DeepLangs.f114845a.m106361a());
            case 6:
                return new DeeplLanguages();
            case 7:
                return new SynchronousLanguagesSupport(MicrosoftLangs.f114856a.m106367a());
            case 8:
                return new SynchronousLanguagesSupport(NLPLangs.f114858a.m106368a());
            case 9:
                return new PapagoLanguageSupport();
            case 10:
                return new SynchronousLanguagesSupport(GoogleOfflineLanguages.f114854a.m106366a());
            case 11:
                return DefaultLanguagesSupport.f114849a;
            case 12:
                return DefaultLanguagesSupport.f114849a;
            case 13:
                return DefaultLanguagesSupport.f114849a;
            case 14:
                return DefaultLanguagesSupport.f114849a;
            case 15:
                return DefaultLanguagesSupport.f114849a;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m106056c(HttpException httpException, StringResource stringResource) {
        Intrinsics.m151744j(httpException, "<this>");
        Intrinsics.m151744j(stringResource, "stringResource");
        int iM165455a = httpException.m165455a();
        if (iM165455a == 230) {
            return StringResKt.m109984b(StringRes.update_application, new Object[0]);
        }
        if (iM165455a == 231) {
            return StringResKt.m109984b(StringRes.update_application, new Object[0]);
        }
        if (iM165455a == 232 || iM165455a == 529) {
            return stringResource.invoke(com.kursx.smartbook.shared.R.string.f117922z, new Object[0]);
        }
        if (iM165455a == 233 || iM165455a == 534) {
            return stringResource.invoke(com.kursx.smartbook.shared.R.string.f117496E0, new Object[0]);
        }
        if (iM165455a == 535) {
            return stringResource.invoke(com.kursx.smartbook.shared.R.string.f117850r, new Object[0]);
        }
        if ((461 <= iM165455a && iM165455a < 471) || (261 <= iM165455a && iM165455a < 271)) {
            return null;
        }
        return "http error " + httpException.m165455a() + ": " + httpException.m165456c();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX INFO: renamed from: d */
    public static final boolean m106057d(ResponseBody responseBody, File file, Function1 function1) {
        FileOutputStream fileOutputStream;
        Intrinsics.m151744j(responseBody, "<this>");
        Intrinsics.m151744j(file, "file");
        InputStream inputStream = null;
        try {
            byte[] bArr = new byte[4096];
            long contentLength = responseBody.getContentLength();
            InputStream inputStreamByteStream = responseBody.byteStream();
            try {
                if (!file.exists()) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    file.createNewFile();
                }
                fileOutputStream = new FileOutputStream(file);
                long j3 = 0;
                while (true) {
                    try {
                        int i3 = inputStreamByteStream.read(bArr);
                        if (i3 == -1) {
                            fileOutputStream.flush();
                            inputStreamByteStream.close();
                            fileOutputStream.close();
                            return true;
                        }
                        fileOutputStream.write(bArr, 0, i3);
                        j3 += (long) i3;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf((((int) j3) * 100) / ((int) contentLength)));
                        }
                    } catch (IOException e3) {
                        e = e3;
                        inputStream = inputStreamByteStream;
                        try {
                            e.printStackTrace();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStream == null) {
                                return false;
                            }
                            fileOutputStream.close();
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStreamByteStream;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                }
            } catch (IOException e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException e5) {
            e = e5;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m106058e(ResponseBody responseBody, File file, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        return m106057d(responseBody, file, function1);
    }
}
