package androidx.content.preferences.core;

import androidx.content.core.CorruptionException;
import androidx.content.core.Serializer;
import androidx.content.preferences.PreferencesMapCompat;
import androidx.content.preferences.PreferencesProto;
import androidx.content.preferences.protobuf.GeneratedMessageLite;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"}, m150671d2 = {"Landroidx/datastore/preferences/core/PreferencesSerializer;", "Landroidx/datastore/core/Serializer;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "()V", "", "value", "Landroidx/datastore/preferences/PreferencesProto$Value;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Landroidx/datastore/preferences/PreferencesProto$Value;", "", "name", "Landroidx/datastore/preferences/core/MutablePreferences;", "mutablePreferences", "", "a", "(Ljava/lang/String;Landroidx/datastore/preferences/PreferencesProto$Value;Landroidx/datastore/preferences/core/MutablePreferences;)V", "Ljava/io/InputStream;", "input", "readFrom", "(Ljava/io/InputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "Ljava/io/OutputStream;", "output", "e", "(Landroidx/datastore/preferences/core/Preferences;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "fileExtension", "()Landroidx/datastore/preferences/core/Preferences;", "defaultValue", "datastore-preferences-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class PreferencesSerializer implements Serializer<Preferences> {

    /* JADX INFO: renamed from: a */
    public static final PreferencesSerializer f36567a = new PreferencesSerializer();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final String fileExtension = "preferences_pb";

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36569a;

        static {
            int[] iArr = new int[PreferencesProto.Value.ValueCase.values().length];
            iArr[PreferencesProto.Value.ValueCase.BOOLEAN.ordinal()] = 1;
            iArr[PreferencesProto.Value.ValueCase.FLOAT.ordinal()] = 2;
            iArr[PreferencesProto.Value.ValueCase.DOUBLE.ordinal()] = 3;
            iArr[PreferencesProto.Value.ValueCase.INTEGER.ordinal()] = 4;
            iArr[PreferencesProto.Value.ValueCase.LONG.ordinal()] = 5;
            iArr[PreferencesProto.Value.ValueCase.STRING.ordinal()] = 6;
            iArr[PreferencesProto.Value.ValueCase.STRING_SET.ordinal()] = 7;
            iArr[PreferencesProto.Value.ValueCase.VALUE_NOT_SET.ordinal()] = 8;
            f36569a = iArr;
        }
    }

    private PreferencesSerializer() {
    }

    /* JADX INFO: renamed from: a */
    private final void m29108a(String name, PreferencesProto.Value value, MutablePreferences mutablePreferences) throws CorruptionException {
        PreferencesProto.Value.ValueCase valueCaseM29068S = value.m29068S();
        switch (valueCaseM29068S == null ? -1 : WhenMappings.f36569a[valueCaseM29068S.ordinal()]) {
            case -1:
                throw new CorruptionException("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                mutablePreferences.m29087j(PreferencesKeys.m29099a(name), Boolean.valueOf(value.m29061K()));
                return;
            case 2:
                mutablePreferences.m29087j(PreferencesKeys.m29101c(name), Float.valueOf(value.m29063N()));
                return;
            case 3:
                mutablePreferences.m29087j(PreferencesKeys.m29100b(name), Double.valueOf(value.m29062M()));
                return;
            case 4:
                mutablePreferences.m29087j(PreferencesKeys.m29102d(name), Integer.valueOf(value.m29064O()));
                return;
            case 5:
                mutablePreferences.m29087j(PreferencesKeys.m29103e(name), Long.valueOf(value.m29065P()));
                return;
            case 6:
                Preferences.Key keyM29104f = PreferencesKeys.m29104f(name);
                String strM29066Q = value.m29066Q();
                Intrinsics.m151743i(strM29066Q, "value.string");
                mutablePreferences.m29087j(keyM29104f, strM29066Q);
                return;
            case 7:
                Preferences.Key keyM29105g = PreferencesKeys.m29105g(name);
                List listM29042H = value.m29067R().m29042H();
                Intrinsics.m151743i(listM29042H, "value.stringSet.stringsList");
                mutablePreferences.m29087j(keyM29105g, CollectionsKt.m151147t1(listM29042H));
                return;
            case 8:
                throw new CorruptionException("Value not set.", null, 2, null);
        }
    }

    /* JADX INFO: renamed from: d */
    private final PreferencesProto.Value m29109d(Object value) {
        if (value instanceof Boolean) {
            GeneratedMessageLite generatedMessageLiteBuild = PreferencesProto.Value.m29053T().m29069s(((Boolean) value).booleanValue()).build();
            Intrinsics.m151743i(generatedMessageLiteBuild, "newBuilder().setBoolean(value).build()");
            return (PreferencesProto.Value) generatedMessageLiteBuild;
        }
        if (value instanceof Float) {
            GeneratedMessageLite generatedMessageLiteBuild2 = PreferencesProto.Value.m29053T().m29071u(((Number) value).floatValue()).build();
            Intrinsics.m151743i(generatedMessageLiteBuild2, "newBuilder().setFloat(value).build()");
            return (PreferencesProto.Value) generatedMessageLiteBuild2;
        }
        if (value instanceof Double) {
            GeneratedMessageLite generatedMessageLiteBuild3 = PreferencesProto.Value.m29053T().m29070t(((Number) value).doubleValue()).build();
            Intrinsics.m151743i(generatedMessageLiteBuild3, "newBuilder().setDouble(value).build()");
            return (PreferencesProto.Value) generatedMessageLiteBuild3;
        }
        if (value instanceof Integer) {
            GeneratedMessageLite generatedMessageLiteBuild4 = PreferencesProto.Value.m29053T().m29072v(((Number) value).intValue()).build();
            Intrinsics.m151743i(generatedMessageLiteBuild4, "newBuilder().setInteger(value).build()");
            return (PreferencesProto.Value) generatedMessageLiteBuild4;
        }
        if (value instanceof Long) {
            GeneratedMessageLite generatedMessageLiteBuild5 = PreferencesProto.Value.m29053T().m29073w(((Number) value).longValue()).build();
            Intrinsics.m151743i(generatedMessageLiteBuild5, "newBuilder().setLong(value).build()");
            return (PreferencesProto.Value) generatedMessageLiteBuild5;
        }
        if (value instanceof String) {
            GeneratedMessageLite generatedMessageLiteBuild6 = PreferencesProto.Value.m29053T().m29074x((String) value).build();
            Intrinsics.m151743i(generatedMessageLiteBuild6, "newBuilder().setString(value).build()");
            return (PreferencesProto.Value) generatedMessageLiteBuild6;
        }
        if (!(value instanceof Set)) {
            throw new IllegalStateException(Intrinsics.m151753s("PreferencesSerializer does not support type: ", value.getClass().getName()));
        }
        GeneratedMessageLite generatedMessageLiteBuild7 = PreferencesProto.Value.m29053T().m29075y(PreferencesProto.StringSet.m29041I().m29043s((Set) value)).build();
        Intrinsics.m151743i(generatedMessageLiteBuild7, "newBuilder().setStringSet(\n                    StringSet.newBuilder().addAllStrings(value as Set<String>)\n                ).build()");
        return (PreferencesProto.Value) generatedMessageLiteBuild7;
    }

    @Override // androidx.content.core.Serializer
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Preferences getDefaultValue() {
        return PreferencesFactory.m29097a();
    }

    /* JADX INFO: renamed from: c */
    public final String m29111c() {
        return fileExtension;
    }

    @Override // androidx.content.core.Serializer
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object writeTo(Preferences preferences, OutputStream outputStream, Continuation continuation) {
        Map mapMo29080a = preferences.mo29080a();
        PreferencesProto.PreferenceMap.Builder builderM29031I = PreferencesProto.PreferenceMap.m29031I();
        for (Map.Entry entry : mapMo29080a.entrySet()) {
            builderM29031I.m29035s(((Preferences.Key) entry.getKey()).getName(), m29109d(entry.getValue()));
        }
        ((PreferencesProto.PreferenceMap) builderM29031I.build()).m29119i(outputStream);
        return Unit.f175455a;
    }

    @Override // androidx.content.core.Serializer
    public Object readFrom(InputStream inputStream, Continuation continuation) throws CorruptionException {
        PreferencesProto.PreferenceMap preferenceMapM29025a = PreferencesMapCompat.INSTANCE.m29025a(inputStream);
        MutablePreferences mutablePreferencesM29098b = PreferencesFactory.m29098b(new Preferences.Pair[0]);
        Map mapM29033F = preferenceMapM29025a.m29033F();
        Intrinsics.m151743i(mapM29033F, "preferencesProto.preferencesMap");
        for (Map.Entry entry : mapM29033F.entrySet()) {
            String name = (String) entry.getKey();
            PreferencesProto.Value value = (PreferencesProto.Value) entry.getValue();
            PreferencesSerializer preferencesSerializer = f36567a;
            Intrinsics.m151743i(name, "name");
            Intrinsics.m151743i(value, "value");
            preferencesSerializer.m29108a(name, value, mutablePreferencesM29098b);
        }
        return mutablePreferencesM29098b.m29093d();
    }
}
