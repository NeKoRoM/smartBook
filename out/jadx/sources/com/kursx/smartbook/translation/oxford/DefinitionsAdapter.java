package com.kursx.smartbook.translation.oxford;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.oxford.OxfordResponse;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u001f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006:"}, m150671d2 = {"Lcom/kursx/smartbook/translation/oxford/DefinitionsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "Lcom/kursx/smartbook/server/oxford/OxfordResponse$Result$LexicalEntry;", "definitions", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "", "language", "word", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "", "recolor", "Lcom/kursx/smartbook/shared/IFonts;", "fonts", "<init>", "(Ljava/util/List;Lcom/kursx/smartbook/server/Server;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/shared/preferences/Colors;ZLcom/kursx/smartbook/shared/IFonts;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", C14170v8.h.f104147L, "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "()I", "j", "Ljava/util/List;", "getDefinitions", "()Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/server/Server;", "getServer", "()Lcom/kursx/smartbook/server/Server;", "l", "Ljava/lang/String;", "getLanguage", "()Ljava/lang/String;", "m", "getWord", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/preferences/Colors;", "getColors", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Z", "getRecolor", "()Z", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/IFonts;", "getFonts", "()Lcom/kursx/smartbook/shared/IFonts;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DefinitionsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final List definitions;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final String language;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final String word;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final boolean recolor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final IFonts fonts;

    public DefinitionsAdapter(List definitions, Server server, String language, String word, Colors colors, boolean z2, IFonts fonts) {
        Intrinsics.m151744j(definitions, "definitions");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(fonts, "fonts");
        this.definitions = definitions;
        this.server = server;
        this.language = language;
        this.word = word;
        this.colors = colors;
        this.recolor = z2;
        this.fonts = fonts;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.definitions.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.m151744j(holder, "holder");
        OxfordResponse.Result.LexicalEntry lexicalEntry = (OxfordResponse.Result.LexicalEntry) this.definitions.get(position);
        View view = holder.itemView;
        Intrinsics.m151742h(view, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) view).setText(lexicalEntry.toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m151744j(parent, "parent");
        TextView textView = new TextView(parent.getContext());
        textView.setTextIsSelectable(true);
        if (this.recolor) {
            Colors colors = this.colors;
            Context context = parent.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            textView.setTextColor(colors.m108904i(context));
            textView.setTypeface(this.fonts.mo107258c());
        }
        return new RecyclerView.ViewHolder(textView) { // from class: com.kursx.smartbook.translation.oxford.DefinitionsAdapter.onCreateViewHolder.1
        };
    }
}
