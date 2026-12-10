package com.kursx.smartbook.files;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u00042\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/files/FilesMvpView;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "Ljava/io/File;", C14170v8.h.f104164b, "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/io/File;)V", "", "path", "M", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/files/FileItem;", "Lkotlin/collections/ArrayList;", "list", "c", "(Ljava/util/ArrayList;)V", "", C14170v8.h.f104147L, TtmlNode.TAG_P, "(I)V", CampaignEx.JSON_KEY_AD_Q, "", "e", "()Z", "files_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface FilesMvpView extends MvpView {

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: G */
    void mo102937G(File file);

    /* JADX INFO: renamed from: M */
    void mo102938M(String path);

    /* JADX INFO: renamed from: c */
    void mo102939c(ArrayList list);

    /* JADX INFO: renamed from: e */
    boolean mo102940e();

    /* JADX INFO: renamed from: p */
    void mo102941p(int position);

    /* JADX INFO: renamed from: q */
    void mo102942q(int position);
}
