package com.kursx.smartbook.server.google;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.ExtensionsKt;
import com.kursx.smartbook.server.ServerImplKt;
import com.kursx.smartbook.server.api.TranslationApi;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.google.GoogleWordTranslator$sendCache$1", m151441f = "GoogleWordTranslator.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, 121, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, m151443m = "invokeSuspend")
final class GoogleWordTranslator$sendCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f114810l;

    /* JADX INFO: renamed from: m */
    Object f114811m;

    /* JADX INFO: renamed from: n */
    int f114812n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ GoogleWordTranslator f114813o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f114814p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Direction f114815q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f114816r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GoogleWordTranslator$sendCache$1(GoogleWordTranslator googleWordTranslator, String str, Direction direction, String str2, Continuation continuation) {
        super(2, continuation);
        this.f114813o = googleWordTranslator;
        this.f114814p = str;
        this.f114815q = direction;
        this.f114816r = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GoogleWordTranslator$sendCache$1(this.f114813o, this.f114814p, this.f114815q, this.f114816r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GoogleWordTranslator$sendCache$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c6 A[Catch: IOException -> 0x002f, HttpException -> 0x0032, TRY_LEAVE, TryCatch #2 {IOException -> 0x002f, HttpException -> 0x0032, blocks: (B:27:0x00a7, B:30:0x00c6, B:11:0x002a), top: B:45:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x006e A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00c9 -> B:22:0x006e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ec -> B:38:0x00ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fa -> B:38:0x00ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0109 -> B:38:0x00ef). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        String str;
        Iterator it2;
        TranslationApi translationApi;
        RequestBody requestBodyCreate;
        String from;
        String to;
        String str2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114812n;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else if (i3 == 2) {
                str = (String) this.f114811m;
                it = (Iterator) this.f114810l;
                try {
                    ResultKt.m150695b(obj);
                    Unit unit = Unit.f175455a;
                } catch (IOException e3) {
                    e3.printStackTrace();
                    Unit unit2 = Unit.f175455a;
                } catch (HttpException e4) {
                    String str3 = str;
                    it2 = it;
                    if (ServerImplKt.m106107d(e4)) {
                        EncrDataImpl encrDataImpl = this.f114813o.encryptedPreferences;
                        this.f114810l = it2;
                        this.f114811m = null;
                        this.f114812n = 3;
                        if (ServerImplKt.m106106c(e4, encrDataImpl, null, null, this, 4, null) == objF) {
                            return objF;
                        }
                    } else if (e4.m165455a() == 503) {
                        e4.printStackTrace();
                        this.f114813o.analytics.m108165h(str3, PglCryptUtils.COMPRESS_FAILED);
                        Unit unit3 = Unit.f175455a;
                    } else {
                        LoggerKt.m108356c(new SmartBookHttpException(e4, "saveGoogle " + str3 + " " + StringsKt.m157995O0(this.f114814p, new String[]{" "}, false, 0, 6, null).size() + " " + this.f114814p.length() + " " + this.f114814p), null, 2, null);
                        Unit unit4 = Unit.f175455a;
                    }
                    it = it2;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) this.f114810l;
                ResultKt.m150695b(obj);
                it = it2;
            }
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                str = (String) entry.getKey();
                translationApi = (TranslationApi) entry.getValue();
                if (Random.INSTANCE.mo151841j(this.f114813o.remoteConfig.mo101052b("google_cache_rate")) == 0) {
                    requestBodyCreate = RequestBody.create(MediaType.parse(C13832nb.f102270L), this.f114816r);
                    from = this.f114815q.getFrom();
                    to = this.f114815q.getTo();
                    str2 = this.f114814p;
                    Intrinsics.m151741g(requestBodyCreate);
                    this.f114810l = it;
                    this.f114811m = str;
                    this.f114812n = 2;
                    if (translationApi.m106239s(from, to, str2, requestBodyCreate, this) == objF) {
                        return objF;
                    }
                    Unit unit5 = Unit.f175455a;
                }
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        OfflineTranslationRepository offlineTranslationRepository = this.f114813o.translationRepository;
        String str4 = this.f114814p;
        WordTranslator translator = this.f114813o.getTranslator();
        Direction direction = this.f114815q;
        String str5 = this.f114816r;
        this.f114812n = 1;
        if (ExtensionsKt.m106054a(offlineTranslationRepository, str4, translator, direction, str5, this) == objF) {
            return objF;
        }
        it = this.f114813o.translatorApiProvider.getApis().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            str = (String) entry2.getKey();
            translationApi = (TranslationApi) entry2.getValue();
            if (Random.INSTANCE.mo151841j(this.f114813o.remoteConfig.mo101052b("google_cache_rate")) == 0) {
                requestBodyCreate = RequestBody.create(MediaType.parse(C13832nb.f102270L), this.f114816r);
                from = this.f114815q.getFrom();
                to = this.f114815q.getTo();
                str2 = this.f114814p;
                Intrinsics.m151741g(requestBodyCreate);
                this.f114810l = it;
                this.f114811m = str;
                this.f114812n = 2;
                if (translationApi.m106239s(from, to, str2, requestBodyCreate, this) == objF) {
                    return objF;
                }
                Unit unit6 = Unit.f175455a;
            }
        }
        return Unit.f175455a;
    }
}
