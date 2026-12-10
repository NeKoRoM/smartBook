package com.kursx.smartbook.files;

import android.content.Intent;
import com.json.C14170v8;
import com.kursx.smartbook.shared.mvp.MvpPresenter;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0006H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/files/FilesMvpPresenter;", "Lcom/kursx/smartbook/shared/mvp/MvpView;", "V", "Lcom/kursx/smartbook/shared/mvp/MvpPresenter;", "Landroid/content/Intent;", "intent", "Ljava/io/File;", TtmlNode.TAG_P, "(Landroid/content/Intent;)Ljava/io/File;", "Lcom/kursx/smartbook/files/FilesAdapter;", "adapter", "Lkotlin/Function2;", "", "Landroid/content/Context;", "", CampaignEx.JSON_KEY_AD_K, "(Lcom/kursx/smartbook/files/FilesAdapter;)Lkotlin/jvm/functions/Function2;", "w", "()V", C14170v8.h.f104164b, "x", "(Ljava/io/File;)V", "files_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface FilesMvpPresenter<V extends MvpView> extends MvpPresenter<V> {
    /* JADX INFO: renamed from: k */
    Function2 mo102960k(FilesAdapter adapter);

    /* JADX INFO: renamed from: p */
    File mo102961p(Intent intent);

    /* JADX INFO: renamed from: w */
    void mo102962w();

    /* JADX INFO: renamed from: x */
    void mo102963x(File file);
}
