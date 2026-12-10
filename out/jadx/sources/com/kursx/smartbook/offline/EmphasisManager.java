package com.kursx.smartbook.offline;

import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.repository.EmphasisRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.EmphasisEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.TextChangeListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u0003EFGBA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122(\u0010\u001a\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0014H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J \u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010%\u001a\u00020$H\u0096@¢\u0006\u0004\b'\u0010(Ji\u00107\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u00162\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020&2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020\u00152\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00020&01j\b\u0012\u0004\u0012\u00020&`22\n\u00105\u001a\u000604R\u00020\u00002\u0006\u00106\u001a\u00020\u0015¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006H"}, m150671d2 = {"Lcom/kursx/smartbook/offline/EmphasisManager;", "Lcom/kursx/smartbook/server/EmphasisM;", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/db/repository/EmphasisRepository;", "emphasisRepository", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "dividingRepository", "<init>", "(Lcom/kursx/smartbook/server/api/Api;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/db/repository/EmphasisRepository;Lcom/kursx/smartbook/db/repository/DividingRepository;)V", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lkotlin/Function3;", "", "", "Lkotlin/coroutines/Continuation;", "", "", "callback", "y", "(Lcom/kursx/smartbook/db/table/BookEntity;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A", "(Lcom/kursx/smartbook/prefs/Preferences;)Ljava/lang/String;", "Landroidx/fragment/app/FragmentActivity;", "activity", "a", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/db/table/BookEntity;)V", "from", "", "catchExceptions", "Lcom/kursx/smartbook/db/table/EmphasisEntity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "text", "Lcom/kursx/smartbook/offline/EmphasisManager$EditEmphasisHolder;", "holder", "emphasis", "Landroid/widget/TextView;", TtmlNode.LEFT, TtmlNode.RIGHT, "index", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "list", "Lcom/kursx/smartbook/offline/EmphasisManager$EditEmphasisAdapter;", "adapter", C14170v8.h.f104147L, "B", "(Ljava/lang/String;Lcom/kursx/smartbook/offline/EmphasisManager$EditEmphasisHolder;Lcom/kursx/smartbook/db/table/EmphasisEntity;Landroid/widget/TextView;Landroid/widget/TextView;ILjava/util/ArrayList;Lcom/kursx/smartbook/offline/EmphasisManager$EditEmphasisAdapter;I)V", "Lcom/kursx/smartbook/server/api/Api;", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "c", "Lcom/kursx/smartbook/common/files/FilesManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/DatabaseHelper;", "e", "Lcom/kursx/smartbook/prefs/Preferences;", "f", "Lcom/kursx/smartbook/db/repository/EmphasisRepository;", "g", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "EditEmphasisAdapter", "EditEmphasisHolder", "EmphasisException", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class EmphasisManager implements EmphasisM {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final EmphasisRepository emphasisRepository;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final DividingRepository dividingRepository;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R'\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Lcom/kursx/smartbook/offline/EmphasisManager$EditEmphasisAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kursx/smartbook/offline/EmphasisManager$EditEmphasisHolder;", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/table/EmphasisEntity;", "Lkotlin/collections/ArrayList;", "list", "<init>", "(Lcom/kursx/smartbook/offline/EmphasisManager;Ljava/util/ArrayList;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "m", "(Landroid/view/ViewGroup;I)Lcom/kursx/smartbook/offline/EmphasisManager$EditEmphasisHolder;", "getItemCount", "()I", "holder", C14170v8.h.f104147L, "", "j", "(Lcom/kursx/smartbook/offline/EmphasisManager$EditEmphasisHolder;I)V", "Ljava/util/ArrayList;", "getList", "()Ljava/util/ArrayList;", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public final class EditEmphasisAdapter extends RecyclerView.Adapter<EditEmphasisHolder> {

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final ArrayList list;

        /* JADX INFO: renamed from: k */
        final /* synthetic */ EmphasisManager f111522k;

        public EditEmphasisAdapter(EmphasisManager emphasisManager, ArrayList list) {
            Intrinsics.m151744j(list, "list");
            this.f111522k = emphasisManager;
            this.list = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final void m104216k(EmphasisManager emphasisManager, String str, EditEmphasisHolder editEmphasisHolder, EmphasisEntity emphasisEntity, TextView textView, TextView textView2, EditEmphasisAdapter editEmphasisAdapter, int i3, View view) {
            emphasisManager.m104211B(str, editEmphasisHolder, emphasisEntity, textView, textView2, 0, editEmphasisAdapter.list, editEmphasisAdapter, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public static final void m104217l(EmphasisManager emphasisManager, String str, EditEmphasisHolder editEmphasisHolder, EmphasisEntity emphasisEntity, TextView textView, TextView textView2, EditEmphasisAdapter editEmphasisAdapter, int i3, View view) {
            emphasisManager.m104211B(str, editEmphasisHolder, emphasisEntity, textView, textView2, 1, editEmphasisAdapter.list, editEmphasisAdapter, i3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.list.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(final EditEmphasisHolder holder, final int position) {
            EditEmphasisHolder holder2 = holder;
            Intrinsics.m151744j(holder2, "holder");
            Object obj = this.list.get(position);
            Intrinsics.m151743i(obj, "get(...)");
            final EmphasisEntity emphasisEntity = (EmphasisEntity) obj;
            holder.getTextView().setText(emphasisEntity.getResponse());
            holder.getVertical().removeAllViews();
            Matcher matcher = Pattern.compile("[А-яёа́-у́]*\\|[А-яёа́-у́]*").matcher(emphasisEntity.getResponse());
            int i3 = 0;
            int i4 = 0;
            while (matcher.find()) {
                final String strGroup = matcher.group(i3);
                Intrinsics.m151741g(strGroup);
                View viewInflate = View.inflate(holder2.itemView.getContext(), com.kursx.smartbook.translation.R.layout.f119851h, null);
                View viewFindViewById = viewInflate.findViewById(com.kursx.smartbook.translation.R.id.f119777S);
                Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
                final TextView textView = (TextView) viewFindViewById;
                View viewFindViewById2 = viewInflate.findViewById(com.kursx.smartbook.translation.R.id.f119779T);
                Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
                final TextView textView2 = (TextView) viewFindViewById2;
                int i5 = i4 + 1;
                int color = ContextCompat.getColor(holder2.itemView.getContext(), i4 % 2 == 0 ? com.kursx.smartbook.res.R.color.f114189a : com.kursx.smartbook.res.R.color.f114206r);
                textView.setTextColor(color);
                textView2.setTextColor(color);
                textView.setText(StringsKt.m157963J(strGroup, "|", "<|", false, 4, null));
                textView2.setText(StringsKt.m157963J(strGroup, "|", "|>", false, 4, null));
                holder.getVertical().addView(viewInflate);
                final EmphasisManager emphasisManager = this.f111522k;
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EmphasisManager.EditEmphasisAdapter.m104216k(emphasisManager, strGroup, holder, emphasisEntity, textView, textView2, this, position, view);
                    }
                });
                final EmphasisManager emphasisManager2 = this.f111522k;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EmphasisManager.EditEmphasisAdapter.m104217l(emphasisManager2, strGroup, holder, emphasisEntity, textView, textView2, this, position, view);
                    }
                });
                holder2 = holder;
                i4 = i5;
                i3 = 0;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public EditEmphasisHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.m151744j(parent, "parent");
            return new EditEmphasisHolder(new LinearLayout(parent.getContext()));
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\t¨\u0006\u0014"}, m150671d2 = {"Lcom/kursx/smartbook/offline/EmphasisManager$EditEmphasisHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/LinearLayout;", TtmlNode.TAG_LAYOUT, "<init>", "(Landroid/widget/LinearLayout;)V", "l", "Landroid/widget/LinearLayout;", "getLayout", "()Landroid/widget/LinearLayout;", "setLayout", "Landroid/widget/TextView;", "m", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "textView", C13832nb.f102296q, "g", "vertical", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class EditEmphasisHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private LinearLayout layout;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private final TextView textView;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private final LinearLayout vertical;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditEmphasisHolder(LinearLayout layout) {
            super(layout);
            Intrinsics.m151744j(layout, "layout");
            this.layout = layout;
            TextView textView = new TextView(this.layout.getContext());
            this.textView = textView;
            LinearLayout linearLayout = new LinearLayout(this.layout.getContext());
            this.vertical = linearLayout;
            this.layout.setOrientation(1);
            textView.setPadding(10, 10, 10, 10);
            linearLayout.setOrientation(1);
            this.layout.addView(textView);
            this.layout.addView(linearLayout);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final TextView getTextView() {
            return this.textView;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final LinearLayout getVertical() {
            return this.vertical;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/offline/EmphasisManager$EmphasisException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", PglCryptUtils.KEY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class EmphasisException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmphasisException(String message) {
            super(message);
            Intrinsics.m151744j(message, "message");
        }
    }

    public EmphasisManager(Api api, AnalyticsImpl analytics, FilesManager filesManager, DatabaseHelper databaseHelper, Preferences prefs, EmphasisRepository emphasisRepository, DividingRepository dividingRepository) {
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(emphasisRepository, "emphasisRepository");
        Intrinsics.m151744j(dividingRepository, "dividingRepository");
        this.api = api;
        this.analytics = analytics;
        this.filesManager = filesManager;
        this.databaseHelper = databaseHelper;
        this.prefs = prefs;
        this.emphasisRepository = emphasisRepository;
        this.dividingRepository = dividingRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final String m104185A(Preferences prefs) {
        return prefs.m104947h(SBKey.MORPHER_TOKEN.f112617c, "18ed2637-cfa0-4a35-93b0-24294eb036c0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final Unit m104186C(EmphasisManager emphasisManager, String hash, String response) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(response, "response");
        emphasisManager.analytics.mo101014a("API_CALL", TuplesKt.m150704a("path", "emphasis/add"));
        Api.DefaultImpls.m106216a(emphasisManager.api, hash, response, null, 4, null).execute();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m104202r(EditText editText, final FragmentActivity fragmentActivity, EmphasisManager emphasisManager, BookEntity bookEntity, View view) {
        if (editText.getText().toString().length() > 0) {
            ActivityExtensionsKt.m108695b(fragmentActivity, new EmphasisManager$click$2$1(emphasisManager, bookEntity, null), new Function1() { // from class: com.kursx.smartbook.offline.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EmphasisManager.m104203s(fragmentActivity, (Result) obj);
                }
            }, true);
        } else {
            Toast.makeText(fragmentActivity, "Need token", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m104203s(FragmentActivity fragmentActivity, Result result) {
        Toast.makeText(fragmentActivity, com.kursx.smartbook.shared.R.string.f117711b7, 0).show();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m104204t(MaterialDialog materialDialog, View view) {
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final void m104205u(EditText editText, final FragmentActivity fragmentActivity, EmphasisManager emphasisManager, BookEntity bookEntity, View view) {
        if (editText.getText().toString().length() > 0) {
            ActivityExtensionsKt.m108695b(fragmentActivity, new EmphasisManager$click$3$1(emphasisManager, bookEntity, null), new Function1() { // from class: com.kursx.smartbook.offline.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EmphasisManager.m104206v(fragmentActivity, (Result) obj);
                }
            }, true);
        } else {
            Toast.makeText(fragmentActivity, "Need token", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Unit m104206v(FragmentActivity fragmentActivity, Result result) {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            Toast.makeText(fragmentActivity, com.kursx.smartbook.shared.R.string.f117711b7, 0).show();
        }
        Throwable thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            Toast.makeText(fragmentActivity, thM150688e.getMessage(), 0).show();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final void m104207w(final FragmentActivity fragmentActivity, final EmphasisManager emphasisManager, View view) {
        ActivityExtensionsKt.m108695b(fragmentActivity, new EmphasisManager$click$4$1(emphasisManager, null), new Function1() { // from class: com.kursx.smartbook.offline.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EmphasisManager.m104208x(fragmentActivity, emphasisManager, (Result) obj);
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m104208x(FragmentActivity fragmentActivity, EmphasisManager emphasisManager, Result result) {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            ArrayList arrayList = (ArrayList) value;
            if (arrayList.isEmpty()) {
                Toast.makeText(fragmentActivity, "All ok", 0).show();
            } else {
                View viewInflate = View.inflate(fragmentActivity, com.kursx.smartbook.reader.R.layout.f112867m, null);
                Intrinsics.m151742h(viewInflate, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                RecyclerView recyclerView = (RecyclerView) viewInflate;
                recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivity));
                recyclerView.setAdapter(new EditEmphasisAdapter(emphasisManager, arrayList));
                MaterialDialog.m43403v(DialogCustomViewExtKt.m43438b(DialogBuilder.f117290a.m108233d(fragmentActivity), null, viewInflate, false, false, false, false, 61, null), Integer.valueOf(android.R.string.ok), null, null, 6, null).show();
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0355  */
    /* JADX WARN: Code duplicated, block: B:38:0x012b A[Catch: BookException -> 0x0064, TryCatch #1 {BookException -> 0x0064, blocks: (B:16:0x005a, B:94:0x030b, B:96:0x0311, B:36:0x0125, B:38:0x012b, B:40:0x0133, B:41:0x0136, B:43:0x0149, B:44:0x0160, B:46:0x0166, B:50:0x01a4, B:52:0x01a8, B:56:0x01de, B:59:0x0206, B:62:0x020e, B:65:0x0225, B:72:0x0266, B:79:0x0283, B:80:0x028c, B:82:0x0292, B:84:0x029e, B:78:0x0271, B:68:0x0234, B:87:0x02c5, B:89:0x02ca, B:93:0x02f7, B:23:0x008b, B:26:0x00b4, B:29:0x00da, B:32:0x0100, B:35:0x0107), top: B:108:0x002a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0133 A[Catch: BookException -> 0x0064, TryCatch #1 {BookException -> 0x0064, blocks: (B:16:0x005a, B:94:0x030b, B:96:0x0311, B:36:0x0125, B:38:0x012b, B:40:0x0133, B:41:0x0136, B:43:0x0149, B:44:0x0160, B:46:0x0166, B:50:0x01a4, B:52:0x01a8, B:56:0x01de, B:59:0x0206, B:62:0x020e, B:65:0x0225, B:72:0x0266, B:79:0x0283, B:80:0x028c, B:82:0x0292, B:84:0x029e, B:78:0x0271, B:68:0x0234, B:87:0x02c5, B:89:0x02ca, B:93:0x02f7, B:23:0x008b, B:26:0x00b4, B:29:0x00da, B:32:0x0100, B:35:0x0107), top: B:108:0x002a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01a4 A[Catch: BookException -> 0x0064, TryCatch #1 {BookException -> 0x0064, blocks: (B:16:0x005a, B:94:0x030b, B:96:0x0311, B:36:0x0125, B:38:0x012b, B:40:0x0133, B:41:0x0136, B:43:0x0149, B:44:0x0160, B:46:0x0166, B:50:0x01a4, B:52:0x01a8, B:56:0x01de, B:59:0x0206, B:62:0x020e, B:65:0x0225, B:72:0x0266, B:79:0x0283, B:80:0x028c, B:82:0x0292, B:84:0x029e, B:78:0x0271, B:68:0x0234, B:87:0x02c5, B:89:0x02ca, B:93:0x02f7, B:23:0x008b, B:26:0x00b4, B:29:0x00da, B:32:0x0100, B:35:0x0107), top: B:108:0x002a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:0x02c5 A[Catch: BookException -> 0x0064, TryCatch #1 {BookException -> 0x0064, blocks: (B:16:0x005a, B:94:0x030b, B:96:0x0311, B:36:0x0125, B:38:0x012b, B:40:0x0133, B:41:0x0136, B:43:0x0149, B:44:0x0160, B:46:0x0166, B:50:0x01a4, B:52:0x01a8, B:56:0x01de, B:59:0x0206, B:62:0x020e, B:65:0x0225, B:72:0x0266, B:79:0x0283, B:80:0x028c, B:82:0x0292, B:84:0x029e, B:78:0x0271, B:68:0x0234, B:87:0x02c5, B:89:0x02ca, B:93:0x02f7, B:23:0x008b, B:26:0x00b4, B:29:0x00da, B:32:0x0100, B:35:0x0107), top: B:108:0x002a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x02ca A[Catch: BookException -> 0x0064, TryCatch #1 {BookException -> 0x0064, blocks: (B:16:0x005a, B:94:0x030b, B:96:0x0311, B:36:0x0125, B:38:0x012b, B:40:0x0133, B:41:0x0136, B:43:0x0149, B:44:0x0160, B:46:0x0166, B:50:0x01a4, B:52:0x01a8, B:56:0x01de, B:59:0x0206, B:62:0x020e, B:65:0x0225, B:72:0x0266, B:79:0x0283, B:80:0x028c, B:82:0x0292, B:84:0x029e, B:78:0x0271, B:68:0x0234, B:87:0x02c5, B:89:0x02ca, B:93:0x02f7, B:23:0x008b, B:26:0x00b4, B:29:0x00da, B:32:0x0100, B:35:0x0107), top: B:108:0x002a, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x02eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x02ec  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0355 -> B:102:0x0358). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x0347 -> B:99:0x034a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: y */
    public final java.lang.Object m104209y(com.kursx.smartbook.p211db.table.BookEntity r21, kotlin.jvm.functions.Function3 r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.offline.EmphasisManager.m104209y(com.kursx.smartbook.db.table.BookEntity, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Unit m104210z(List it) {
        Intrinsics.m151744j(it, "it");
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: B */
    public final void m104211B(String text, EditEmphasisHolder holder, EmphasisEntity emphasis, TextView left, TextView right, int index, ArrayList list, EditEmphasisAdapter adapter, int position) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(emphasis, "emphasis");
        Intrinsics.m151744j(left, "left");
        Intrinsics.m151744j(right, "right");
        Intrinsics.m151744j(list, "list");
        Intrinsics.m151744j(adapter, "adapter");
        String strJ = StringsKt.m157963J(holder.getTextView().getText().toString(), text, (String) StringsKt.m157995O0(text, new String[]{"|"}, false, 0, 6, null).get(index), false, 4, null);
        holder.getTextView().setText(strJ);
        this.emphasisRepository.m101582c(emphasis, strJ, new Function2() { // from class: com.kursx.smartbook.offline.i
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return EmphasisManager.m104186C(this.f111936b, (String) obj, (String) obj2);
            }
        });
        ViewExtensionsKt.m108795p(left);
        ViewExtensionsKt.m108795p(right);
        if (StringsKt.m158007W(strJ, "|", false, 2, null) || list.size() <= position) {
            return;
        }
        list.remove(position);
        adapter.notifyItemRemoved(position);
    }

    @Override // com.kursx.smartbook.server.EmphasisM
    /* JADX INFO: renamed from: a */
    public void mo104212a(final FragmentActivity activity, final BookEntity bookEntity) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        View viewInflate = View.inflate(activity, R.layout.f111756b, null);
        View viewFindViewById = viewInflate.findViewById(R.id.f111742g);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        final EditText editText = (EditText) viewFindViewById;
        editText.setText(this.prefs.m104947h(SBKey.MORPHER_TOKEN.f112617c, ""));
        editText.addTextChangedListener(new TextChangeListener() { // from class: com.kursx.smartbook.offline.EmphasisManager$click$1
            @Override // com.kursx.smartbook.shared.interfaces.TextChangeListener, android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                Intrinsics.m151744j(s2, "s");
                this.f111526b.prefs.m104931C(SBKey.MORPHER_TOKEN.f112617c, ViewExtensionsKt.m108775H(editText));
            }
        });
        Intrinsics.m151741g(viewInflate);
        ViewExtensionsKt.m108791l(viewInflate, R.id.f111739d).setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmphasisManager.m104202r(editText, activity, this, bookEntity, view);
            }
        });
        ViewExtensionsKt.m108791l(viewInflate, R.id.f111740e).setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmphasisManager.m104205u(editText, activity, this, bookEntity, view);
            }
        });
        ViewExtensionsKt.m108791l(viewInflate, R.id.f111741f).setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmphasisManager.m104207w(activity, this, view);
            }
        });
        final MaterialDialog materialDialogM43438b = DialogCustomViewExtKt.m43438b(DialogBuilder.f117290a.m108233d(activity), null, viewInflate, false, false, false, false, 61, null);
        materialDialogM43438b.show();
        ViewExtensionsKt.m108791l(viewInflate, R.id.f111738c).setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.offline.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EmphasisManager.m104204t(materialDialogM43438b, view);
            }
        });
    }

    @Override // com.kursx.smartbook.server.EmphasisM
    /* JADX INFO: renamed from: b */
    public Object mo104213b(String str, boolean z2, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new EmphasisManager$convertEmphasis$2(this, str, z2, null), continuation);
    }
}
