package com.kursx.smartbook.store;

import com.google.android.gms.common.Scopes;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.dto.UserResponse;
import com.kursx.smartbook.shared.dto.UserResponseKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u000022\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001B/\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J.\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0014\u001a\u00020\u0004H\u0096B¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/store/SendPaymentsUseCase;", "Lkotlin/Function3;", "", "", "Lcom/kursx/smartbook/common/UserDto;", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/auth/server/AuthApi;", "api", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Ljavax/inject/Provider;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "payments", "userDto", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Lcom/kursx/smartbook/common/UserDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/prefs/Preferences;", "c", "Ljavax/inject/Provider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/Profile;", "f", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SendPaymentsUseCase implements Function3<List<? extends String>, UserDto, Continuation<? super Result<? extends UserDto>>, Object>, SuspendFunction {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Provider api;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: com.kursx.smartbook.store.SendPaymentsUseCase$invoke$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.store.SendPaymentsUseCase", m151441f = "SendPaymentsUseCase.kt", m151442l = {44}, m151443m = "invoke-0E7RQCE")
    static final class C157751 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f119116l;

        /* JADX INFO: renamed from: m */
        Object f119117m;

        /* JADX INFO: renamed from: n */
        Object f119118n;

        /* JADX INFO: renamed from: o */
        Object f119119o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f119120p;

        /* JADX INFO: renamed from: r */
        int f119122r;

        C157751(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f119120p = obj;
            this.f119122r |= Integer.MIN_VALUE;
            return SendPaymentsUseCase.this.invoke(null, null, this);
        }
    }

    public SendPaymentsUseCase(Preferences prefs, Provider api, Profile profile, AnalyticsImpl analytics) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(analytics, "analytics");
        this.prefs = prefs;
        this.api = api;
        this.profile = profile;
        this.analytics = analytics;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object invoke(List list, UserDto userDto, Continuation continuation) {
        C157751 c157751;
        String email;
        SendPaymentsUseCase sendPaymentsUseCase;
        List list2;
        List list3;
        if (continuation instanceof C157751) {
            c157751 = (C157751) continuation;
            int i3 = c157751.f119122r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c157751.f119122r = i3 - Integer.MIN_VALUE;
            } else {
                c157751 = new C157751(continuation);
            }
        } else {
            c157751 = new C157751(continuation);
        }
        Object obj = c157751.f119120p;
        Object objF = IntrinsicsKt.m151432f();
        String str = c157751.f119122r;
        try {
            if (str == 0) {
                ResultKt.m150695b(obj);
                if (userDto.getId() != null && (email = userDto.getEmail()) != null) {
                    List listO0 = StringsKt.m157995O0(this.prefs.m104947h(SBKey.SENT_PAYMENT_TOKENS.f112668c, ""), new String[]{StringUtils.COMMA}, false, 0, 6, null);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listO0) {
                        if (((String) obj2).length() > 0) {
                            arrayList.add(obj2);
                        }
                    }
                    Gson gson = new Gson();
                    List<String> list4 = list;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list4, 10));
                    for (String str2 : list4) {
                        arrayList2.add(TuplesKt.m150704a(((JsonObject) gson.m87082m(str2, JsonObject.class)).m87131o("purchaseToken").mo87119h(), str2));
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : arrayList2) {
                        if (!arrayList.contains((String) ((Pair) obj3).getFirst())) {
                            arrayList3.add(obj3);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        this.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "user/payments"));
                        AuthApi authApi = (AuthApi) this.api.get();
                        ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(arrayList3, 10));
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            arrayList4.add((String) ((Pair) it.next()).getSecond());
                        }
                        c157751.f119116l = this;
                        c157751.f119117m = email;
                        c157751.f119118n = arrayList;
                        c157751.f119119o = arrayList3;
                        c157751.f119122r = 1;
                        Object objM100166b = authApi.m100166b(email, arrayList4, c157751);
                        if (objM100166b == objF) {
                            return objF;
                        }
                        sendPaymentsUseCase = this;
                        list2 = arrayList;
                        list3 = arrayList3;
                        obj = objM100166b;
                        str = email;
                    }
                    return Result.m150684a(Result.m150685b(null));
                }
                return Result.m150684a(Result.m150685b(null));
            }
            if (str != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list3 = (List) c157751.f119119o;
            list2 = (List) c157751.f119118n;
            String str3 = (String) c157751.f119117m;
            sendPaymentsUseCase = (SendPaymentsUseCase) c157751.f119116l;
            ResultKt.m150695b(obj);
            str = str3;
            UserDto userDtoM108678a = UserResponseKt.m108678a((UserResponse) obj);
            List list5 = list2;
            List list6 = list3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.m151055y(list6, 10));
            Iterator it2 = list6.iterator();
            while (it2.hasNext()) {
                arrayList5.add((String) ((Pair) it2.next()).getFirst());
            }
            sendPaymentsUseCase.prefs.m104931C(SBKey.SENT_PAYMENT_TOKENS.f112668c, CollectionsKt.m151091E0(CollectionsKt.m151106T0(list5, arrayList5), StringUtils.COMMA, null, null, 0, null, null, 62, null));
            sendPaymentsUseCase.profile.m108394a(userDtoM108678a);
            return Result.m150684a(Result.m150685b(userDtoM108678a));
        } catch (IOException e3) {
            Result.Companion companion = Result.INSTANCE;
            return Result.m150684a(Result.m150685b(ResultKt.m150694a(e3)));
        } catch (HttpException e4) {
            LoggerKt.m108355b(e4, "SendPaymentsUseCase " + str);
        }
    }
}
