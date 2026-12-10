package com.yandex.div.core.expression.storedvalues;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.data.StoredValue;
import com.yandex.div.evaluable.types.Color;
import com.yandex.div.evaluable.types.Url;
import com.yandex.div.storage.DivStorageComponent;
import com.yandex.div.storage.RawJsonRepository;
import com.yandex.div.storage.RawJsonRepositoryException;
import com.yandex.div.storage.RawJsonRepositoryResult;
import com.yandex.div.storage.rawjson.RawJson;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0011\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0012¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u000b*\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0015\u001a\u00020\u000b*\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0012¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001b\u001a\u00020\u001a*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000eH\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u0017*\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0012¢\u0006\u0004\b\u001f\u0010 J%\u0010\"\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\"\u0010#J+\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8RX\u0092\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u001d8RX\u0092\u0004¢\u0006\u0006\u001a\u0004\b)\u0010.¨\u00060"}, m150671d2 = {"Lcom/yandex/div/core/expression/storedvalues/StoredValuesController;", "", "Lcom/yandex/yatagan/Lazy;", "Lcom/yandex/div/storage/DivStorageComponent;", "divStorageComponentLazy", "<init>", "(Lcom/yandex/yatagan/Lazy;)V", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "", "Lcom/yandex/div/storage/RawJsonRepositoryException;", "errors", "", "e", "(Lcom/yandex/div/core/view2/errors/ErrorCollector;Ljava/util/List;)V", "", "name", "unknownType", "f", "(Lcom/yandex/div/core/view2/errors/ErrorCollector;Ljava/lang/String;Ljava/lang/String;)V", "", "cause", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/core/view2/errors/ErrorCollector;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lorg/json/JSONObject;", "Lcom/yandex/div/data/StoredValue$Type;", "type", "Lcom/yandex/div/data/StoredValue;", "i", "(Lorg/json/JSONObject;Lcom/yandex/div/data/StoredValue$Type;Ljava/lang/String;)Lcom/yandex/div/data/StoredValue;", "", "lifetime", "h", "(Lcom/yandex/div/data/StoredValue;J)Lorg/json/JSONObject;", "errorCollector", "c", "(Ljava/lang/String;Lcom/yandex/div/core/view2/errors/ErrorCollector;)Lcom/yandex/div/data/StoredValue;", "storedValue", "", "g", "(Lcom/yandex/div/data/StoredValue;JLcom/yandex/div/core/view2/errors/ErrorCollector;)Z", "Lcom/yandex/div/storage/RawJsonRepository;", "a", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/yandex/div/storage/RawJsonRepository;", "rawJsonRepository", "()J", "currentTime", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public class StoredValuesController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy rawJsonRepository;

    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132058a;

        static {
            int[] iArr = new int[StoredValue.Type.values().length];
            try {
                iArr[StoredValue.Type.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StoredValue.Type.INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StoredValue.Type.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StoredValue.Type.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StoredValue.Type.COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StoredValue.Type.URL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f132058a = iArr;
        }
    }

    public StoredValuesController(final com.yandex.yatagan.Lazy divStorageComponentLazy) {
        Intrinsics.m151744j(divStorageComponentLazy, "divStorageComponentLazy");
        this.rawJsonRepository = LazyKt.m150666b(new Function0<RawJsonRepository>() { // from class: com.yandex.div.core.expression.storedvalues.StoredValuesController$rawJsonRepository$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RawJsonRepository invoke() {
                return ((DivStorageComponent) divStorageComponentLazy.get()).getRawJsonRepository();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private long m120423a() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    private RawJsonRepository m120424b() {
        return (RawJsonRepository) this.rawJsonRepository.getValue();
    }

    /* JADX INFO: renamed from: d */
    private void m120425d(ErrorCollector errorCollector, String str, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append("Stored value '");
        sb.append(str);
        sb.append("' declaration failed: ");
        sb.append(th != null ? th.getMessage() : null);
        StoredValueDeclarationException storedValueDeclarationException = new StoredValueDeclarationException(sb.toString(), th);
        if (errorCollector != null) {
            errorCollector.m122380e(storedValueDeclarationException);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m120426e(ErrorCollector errorCollector, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            errorCollector.m122380e((RawJsonRepositoryException) it.next());
        }
    }

    /* JADX INFO: renamed from: f */
    private void m120427f(ErrorCollector errorCollector, String str, String str2) {
        StoredValueDeclarationException storedValueDeclarationException = new StoredValueDeclarationException("Stored value '" + str + "' declaration failed because of unknown type '" + str2 + '\'', null, 2, null);
        if (errorCollector != null) {
            errorCollector.m122380e(storedValueDeclarationException);
        }
    }

    /* JADX INFO: renamed from: h */
    private JSONObject m120428h(StoredValue storedValue, long j3) throws JSONException {
        Object string;
        if (storedValue instanceof StoredValue.StringStoredValue ? true : storedValue instanceof StoredValue.IntegerStoredValue ? true : storedValue instanceof StoredValue.BooleanStoredValue ? true : storedValue instanceof StoredValue.DoubleStoredValue) {
            string = storedValue.m122802c();
        } else {
            if (!(storedValue instanceof StoredValue.UrlStoredValue ? true : storedValue instanceof StoredValue.ColorStoredValue)) {
                throw new NoWhenBranchMatchedException();
            }
            string = storedValue.m122802c().toString();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("expiration_time", m120423a() + (j3 * ((long) 1000)));
        jSONObject.put("type", StoredValue.Type.INSTANCE.m122811b(storedValue.m122801b()));
        jSONObject.put("value", string);
        return jSONObject;
    }

    /* JADX INFO: renamed from: i */
    private StoredValue m120429i(JSONObject jSONObject, StoredValue.Type type, String str) throws JSONException {
        switch (WhenMappings.f132058a[type.ordinal()]) {
            case 1:
                String string = jSONObject.getString("value");
                Intrinsics.m151743i(string, "getString(KEY_VALUE)");
                return new StoredValue.StringStoredValue(str, string);
            case 2:
                return new StoredValue.IntegerStoredValue(str, jSONObject.getLong("value"));
            case 3:
                return new StoredValue.BooleanStoredValue(str, jSONObject.getBoolean("value"));
            case 4:
                return new StoredValue.DoubleStoredValue(str, jSONObject.getDouble("value"));
            case 5:
                Color.Companion companion = Color.INSTANCE;
                String string2 = jSONObject.getString("value");
                Intrinsics.m151743i(string2, "getString(KEY_VALUE)");
                return new StoredValue.ColorStoredValue(str, companion.m123115b(string2), null);
            case 6:
                Url.Companion companion2 = Url.INSTANCE;
                String string3 = jSONObject.getString("value");
                Intrinsics.m151743i(string3, "getString(KEY_VALUE)");
                return new StoredValue.UrlStoredValue(str, companion2.m123131a(string3), null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: c */
    public StoredValue m120430c(String name, ErrorCollector errorCollector) {
        JSONObject data;
        Intrinsics.m151744j(name, "name");
        final String str = "stored_value_" + name;
        RawJsonRepositoryResult rawJsonRepositoryResultMo124325a = m120424b().mo124325a(CollectionsKt.m151033e(str));
        if (errorCollector != null) {
            m120426e(errorCollector, rawJsonRepositoryResultMo124325a.getErrors());
        }
        RawJson rawJson = (RawJson) CollectionsKt.m151152w0(rawJsonRepositoryResultMo124325a.getResultData());
        if (rawJson != null && (data = rawJson.getData()) != null) {
            if (data.has("expiration_time")) {
                if (m120423a() >= data.getLong("expiration_time")) {
                    m120424b().mo124327c(new Function1<RawJson, Boolean>() { // from class: com.yandex.div.core.expression.storedvalues.StoredValuesController$getStoredValue$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(RawJson it) {
                            Intrinsics.m151744j(it, "it");
                            return Boolean.valueOf(Intrinsics.m151739e(it.getId(), str));
                        }
                    });
                    return null;
                }
            }
            try {
                String typeStrValue = data.getString("type");
                StoredValue.Type.Companion companion = StoredValue.Type.INSTANCE;
                Intrinsics.m151743i(typeStrValue, "typeStrValue");
                StoredValue.Type typeM122810a = companion.m122810a(typeStrValue);
                if (typeM122810a != null) {
                    return m120429i(data, typeM122810a, name);
                }
                m120427f(errorCollector, name, typeStrValue);
                return null;
            } catch (JSONException e3) {
                m120425d(errorCollector, name, e3);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m120431g(StoredValue storedValue, long lifetime, ErrorCollector errorCollector) {
        Intrinsics.m151744j(storedValue, "storedValue");
        RawJsonRepositoryResult rawJsonRepositoryResultMo124326b = m120424b().mo124326b(new RawJsonRepository.Payload(CollectionsKt.m151033e(RawJson.INSTANCE.m124413a("stored_value_" + storedValue.getName(), m120428h(storedValue, lifetime))), null, 2, null));
        if (errorCollector != null) {
            m120426e(errorCollector, rawJsonRepositoryResultMo124326b.getErrors());
        }
        return rawJsonRepositoryResultMo124326b.getErrors().isEmpty();
    }
}
