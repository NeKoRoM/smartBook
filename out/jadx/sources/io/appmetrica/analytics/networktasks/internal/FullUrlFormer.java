package io.appmetrica.analytics.networktasks.internal;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.networktasks.impl.C24685c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FullUrlFormer<T> {

    /* JADX INFO: renamed from: a */
    private List f166257a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private int f166258b = -1;

    /* JADX INFO: renamed from: c */
    private String f166259c;

    /* JADX INFO: renamed from: d */
    private final IParamsAppender f166260d;

    /* JADX INFO: renamed from: e */
    private final ConfigProvider f166261e;

    public FullUrlFormer(@NonNull IParamsAppender<T> iParamsAppender, @NonNull ConfigProvider<T> configProvider) {
        this.f166260d = iParamsAppender;
        this.f166261e = configProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void buildAndSetFullHostUrl() {
        Uri.Builder builderBuildUpon = Uri.parse((String) this.f166257a.get(this.f166258b)).buildUpon();
        this.f166260d.appendParams(builderBuildUpon, this.f166261e.getConfig());
        this.f166259c = builderBuildUpon.build().toString();
    }

    @Nullable
    public List<String> getAllHosts() {
        return this.f166257a;
    }

    @Nullable
    public String getUrl() {
        return new C24685c(this.f166259c).f166232a;
    }

    public boolean hasMoreHosts() {
        return this.f166258b + 1 < this.f166257a.size();
    }

    public void incrementAttemptNumber() {
        this.f166258b++;
    }

    public void setHosts(@Nullable List<String> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f166257a = list;
    }
}
