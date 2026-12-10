package com.kursx.smartbook.home.adapter.holder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.adapter.holder.RewordHolder;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R\u001c\u0010\u001c\u001a\n \u0016*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/home/adapter/holder/RewordHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lkotlin/Function1;", "", "", "onOpen", "onClose", "<init>", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "j", "(Ljava/lang/String;)I", C14170v8.h.f104159W, CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$App;", "item", "l", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$App;)V", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "Landroid/widget/ImageView;", "logo", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", "description", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class RewordHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ImageView logo;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final TextView description;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewordHolder(ViewGroup parent, final Function1 onOpen, final Function1 onClose) {
        super(ViewExtensionsKt.m108794o(parent, R.layout.f117450i));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(onOpen, "onOpen");
        Intrinsics.m151744j(onClose, "onClose");
        this.logo = (ImageView) this.itemView.findViewById(com.kursx.smartbook.home.R.id.f109751h);
        this.description = (TextView) this.itemView.findViewById(com.kursx.smartbook.home.R.id.f109757n);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: n0.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RewordHolder.m103238h(onOpen, this, view);
            }
        });
        View itemView = this.itemView;
        Intrinsics.m151743i(itemView, "itemView");
        ViewExtensionsKt.m108799t(itemView, com.kursx.smartbook.home.R.id.f109755l, new Function1() { // from class: n0.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RewordHolder.m103239i(onClose, this, (View) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m103238h(Function1 function1, RewordHolder rewordHolder, View view) {
        Integer numM108801v = ViewExtensionsKt.m108801v(rewordHolder);
        if (numM108801v != null) {
            function1.invoke(numM108801v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m103239i(Function1 function1, RewordHolder rewordHolder, View it) {
        Intrinsics.m151744j(it, "it");
        Integer numM108801v = ViewExtensionsKt.m108801v(rewordHolder);
        if (numM108801v == null) {
            return Unit.f175455a;
        }
        function1.invoke(numM108801v);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: j */
    private final int m103240j(String packageName) {
        if (Intrinsics.m151739e(packageName, ViewExtensionsKt.m108792m(this).getString(R.string.f117464A4))) {
            return R.string.f117927z4;
        }
        return Intrinsics.m151739e(packageName, ViewExtensionsKt.m108792m(this).getString(R.string.f117751g)) ? R.string.f117742f : R.string.f117636T5;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: k */
    private final int m103241k(String key) {
        switch (key.hashCode()) {
            case 3152:
                if (key.equals(TtmlNode.TAG_BR)) {
                    return com.kursx.smartbook.home.R.drawable.f109716n;
                }
                break;
            case 3184:
                if (key.equals("cs")) {
                    return com.kursx.smartbook.home.R.drawable.f109704b;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_RELOAD_ERROR /* 3201 */:
                if (key.equals(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
                    return com.kursx.smartbook.home.R.drawable.f109705c;
                }
                break;
            case 3241:
                if (key.equals("en")) {
                    return com.kursx.smartbook.home.R.drawable.f109706d;
                }
                break;
            case 3246:
                if (key.equals("es")) {
                    return com.kursx.smartbook.home.R.drawable.f109707e;
                }
                break;
            case 3267:
                if (key.equals("fi")) {
                    return com.kursx.smartbook.home.R.drawable.f109708f;
                }
                break;
            case 3276:
                if (key.equals("fr")) {
                    return com.kursx.smartbook.home.R.drawable.f109709g;
                }
                break;
            case 3371:
                if (key.equals("it")) {
                    return com.kursx.smartbook.home.R.drawable.f109710h;
                }
                break;
            case 3383:
                if (key.equals("ja")) {
                    return com.kursx.smartbook.home.R.drawable.f109711i;
                }
                break;
            case 3428:
                if (key.equals("ko")) {
                    return com.kursx.smartbook.home.R.drawable.f109712j;
                }
                break;
            case 3518:
                if (key.equals("nl")) {
                    return com.kursx.smartbook.home.R.drawable.f109713k;
                }
                break;
            case 3580:
                if (key.equals("pl")) {
                    return com.kursx.smartbook.home.R.drawable.f109714l;
                }
                break;
            case 3588:
                if (key.equals("pt")) {
                    return com.kursx.smartbook.home.R.drawable.f109717o;
                }
                break;
            case 3651:
                if (key.equals("ru")) {
                    return com.kursx.smartbook.home.R.drawable.f109718p;
                }
                break;
            case 3666:
                if (key.equals("se")) {
                    return com.kursx.smartbook.home.R.drawable.f109719q;
                }
                break;
            case 3710:
                if (key.equals("tr")) {
                    return com.kursx.smartbook.home.R.drawable.f109720r;
                }
                break;
            case 3886:
                if (key.equals("zh")) {
                    return com.kursx.smartbook.home.R.drawable.f109721s;
                }
                break;
            case 3738161:
                if (key.equals("zhtw")) {
                    return com.kursx.smartbook.home.R.drawable.f109721s;
                }
                break;
            case 106984555:
                if (key.equals("pt_br")) {
                    return com.kursx.smartbook.home.R.drawable.f109715m;
                }
                break;
            case 1429786185:
                if (key.equals("memeglish")) {
                    return com.kursx.smartbook.home.R.drawable.f109703a;
                }
                break;
            case 1555005614:
                if (key.equals("alcogram")) {
                    return com.kursx.smartbook.home.R.mipmap.f109783a;
                }
                break;
        }
        return com.kursx.smartbook.settings.R.drawable.f115280b;
    }

    /* JADX INFO: renamed from: l */
    public final void m103242l(HomeAdapterItem.App item) {
        Intrinsics.m151744j(item, "item");
        this.logo.setImageResource(m103241k(item.getCom.ironsource.v8.h.W java.lang.String()));
        this.description.setText(m103240j(item.getPackageName()));
    }
}
