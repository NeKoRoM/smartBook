package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class RequestDataHolder {

    /* JADX INFO: renamed from: a */
    private NetworkTask.Method f166279a = NetworkTask.Method.GET;

    /* JADX INFO: renamed from: b */
    private final HashMap f166280b = new HashMap();

    /* JADX INFO: renamed from: c */
    private byte[] f166281c = null;

    /* JADX INFO: renamed from: d */
    private Long f166282d;

    /* JADX INFO: renamed from: e */
    private Integer f166283e;

    public void applySendTime(long j3) {
        this.f166282d = Long.valueOf(j3);
        this.f166283e = Integer.valueOf(((GregorianCalendar) Calendar.getInstance()).getTimeZone().getOffset(TimeUnit.MILLISECONDS.toSeconds(j3) * 1000) / 1000);
    }

    @NonNull
    public Map<String, List<String>> getHeaders() {
        return this.f166280b;
    }

    @NonNull
    public NetworkTask.Method getMethod() {
        return this.f166279a;
    }

    @Nullable
    public byte[] getPostData() {
        return this.f166281c;
    }

    @Nullable
    public Long getSendTimestamp() {
        return this.f166282d;
    }

    @Nullable
    public Integer getSendTimezoneSec() {
        return this.f166283e;
    }

    public void setHeader(@NonNull String str, @NonNull String... strArr) {
        this.f166280b.put(str, Arrays.asList(strArr));
    }

    public void setPostData(@Nullable byte[] bArr) {
        this.f166279a = NetworkTask.Method.POST;
        this.f166281c = bArr;
    }
}
