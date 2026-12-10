package ru.yoomoney.sdk.yoopinning;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/ETagRepositoryImpl;", "Lru/yoomoney/sdk/yoopinning/ETagRepository;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "eTag", "", "saveETag", "(Ljava/lang/String;)V", "getLastETag", "()Ljava/lang/String;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "a", "Landroid/content/SharedPreferences;", "sharedPref", "Companion", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ETagRepositoryImpl implements ETagRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SharedPreferences sharedPref;

    public ETagRepositoryImpl(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.sharedPref = context.getSharedPreferences("ru.yoomoney.sdk.yoopinning.PREFERENCE_FILE_KEY", 0);
    }

    @Override // ru.yoomoney.sdk.yoopinning.ETagRepository
    @NotNull
    public String getLastETag() {
        String string = this.sharedPref.getString("ru.yoomoney.sdk.yoopinning.PREFERENCE_ETAG_KEY", "");
        return string == null ? "" : string;
    }

    @Override // ru.yoomoney.sdk.yoopinning.ETagRepository
    public void saveETag(@NotNull String eTag) {
        Intrinsics.m151744j(eTag, "eTag");
        SharedPreferences.Editor editorEdit = this.sharedPref.edit();
        editorEdit.putString("ru.yoomoney.sdk.yoopinning.PREFERENCE_ETAG_KEY", eTag);
        editorEdit.apply();
    }
}
