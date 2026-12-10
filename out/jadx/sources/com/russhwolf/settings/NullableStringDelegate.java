package com.russhwolf.settings;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/russhwolf/settings/NullableStringDelegate;", "Lcom/russhwolf/settings/OptionalKeyDelegate;", "", C14170v8.h.f104159W, "c", "(Ljava/lang/String;)Ljava/lang/String;", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/russhwolf/settings/Settings;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/russhwolf/settings/Settings;", "settings", "multiplatform-settings_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class NullableStringDelegate extends OptionalKeyDelegate<String> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Settings settings;

    @Override // com.russhwolf.settings.OptionalKeyDelegate
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String mo119352a(String key) {
        Intrinsics.m151744j(key, "key");
        Settings settings = this.settings;
        KClass kClassM151767b = Reflection.m151767b(String.class);
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Integer.TYPE))) {
            return (String) settings.mo119391e(key);
        }
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Long.TYPE))) {
            return (String) settings.mo119395m(key);
        }
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(String.class))) {
            return settings.mo119390c(key);
        }
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Float.TYPE))) {
            return (String) settings.mo119388a(key);
        }
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Double.TYPE))) {
            return (String) settings.mo119392f(key);
        }
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Boolean.TYPE))) {
            return (String) settings.mo119394l(key);
        }
        throw new IllegalArgumentException("Invalid type!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.russhwolf.settings.OptionalKeyDelegate
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo119353b(String key, String value) {
        Intrinsics.m151744j(key, "key");
        Settings settings = this.settings;
        if (value == 0) {
            settings.remove(key);
            return;
        }
        KClass kClassM151767b = Reflection.m151767b(String.class);
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Integer.TYPE))) {
            settings.putInt(key, ((Integer) value).intValue());
            return;
        }
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Long.TYPE))) {
            settings.putLong(key, ((Long) value).longValue());
            return;
        }
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(String.class))) {
            settings.putString(key, value);
            return;
        }
        if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Float.TYPE))) {
            settings.putFloat(key, ((Float) value).floatValue());
        } else if (Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Double.TYPE))) {
            settings.mo119396o(key, ((Double) value).doubleValue());
        } else {
            if (!Intrinsics.m151739e(kClassM151767b, Reflection.m151767b(Boolean.TYPE))) {
                throw new IllegalArgumentException("Invalid type!");
            }
            settings.putBoolean(key, ((Boolean) value).booleanValue());
        }
    }
}
