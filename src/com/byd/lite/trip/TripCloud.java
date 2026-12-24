package com.byd.lite.trip;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.collection.SieveCacheKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.byd.lite.range.RangeDisplay;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: TripCloud.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002/0B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0016\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020!H\u0002J\u0018\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0002J\u001a\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0002J\u0019\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010.R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00058@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011"}, d2 = {"Lcom/byd/lite/trip/TripCloud;", "", "<init>", "()V", "BASE", "", "generation", "", "busy", "", "cookie", "restored", "<set-?>", "sessionMessage", "getSessionMessage$main", "()Ljava/lang/String;", "setSessionMessage", "(Ljava/lang/String;)V", "sessionMessage$delegate", "Landroidx/compose/runtime/MutableState;", "restore", "", "context", "Landroid/content/Context;", "expired", "provider", "Lcom/byd/lite/trip/RecentTripProvider;", "logout", "refreshInBackground", "loginDialog", "scope", "Lkotlinx/coroutines/CoroutineScope;", "connection", "Ljava/net/HttpURLConnection;", "path", "body", "c", "login", HintConstants.AUTOFILL_HINT_USERNAME, HintConstants.AUTOFILL_HINT_PASSWORD, "vehicleName", "session", "vin", "parseTime", "", "value", "(Ljava/lang/Object;)Ljava/lang/Long;", "AuthExpired", "CloudProvider"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TripCloud {
    private static final String BASE = "https://byd.qiyork.icu";
    private static boolean busy;
    private static String cookie;
    private static int generation;
    private static boolean restored;
    public static final TripCloud INSTANCE = new TripCloud();

    /* JADX INFO: renamed from: sessionMessage$delegate, reason: from kotlin metadata */
    private static final MutableState sessionMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: TripCloud.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/byd/lite/trip/TripCloud$AuthExpired;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AuthExpired extends Exception {
        public static final int $stable = 0;
    }

    private TripCloud() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSessionMessage(String str) {
        sessionMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getSessionMessage$main() {
        return (String) sessionMessage.getValue();
    }

    public final void restore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (restored) {
            return;
        }
        restored = true;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        SessionVault sessionVault = new SessionVault(applicationContext);
        if (sessionVault.exists()) {
            try {
                String strLoad = sessionVault.load();
                cookie = strLoad;
                RecentTripSource.install(new CloudProvider(strLoad));
            } catch (Exception unused) {
                sessionVault.clear();
                setSessionMessage("本地会话不可用，请重新登录行程云端");
            }
        }
    }

    public final void expired(Context context, RecentTripProvider provider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (RecentTripSource.INSTANCE.getProvider$main() != provider) {
            return;
        }
        logout(context);
        setSessionMessage("行程云端会话已过期，请重新登录");
    }

    public final void logout(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        generation++;
        busy = false;
        cookie = null;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        new SessionVault(applicationContext).clear();
        setSessionMessage(null);
        RecentTripSource.install(null);
    }

    @JvmStatic
    public static final void refreshInBackground(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        SessionVault sessionVault = new SessionVault(applicationContext);
        if (sessionVault.exists()) {
            try {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new C03471(sessionVault.load(), applicationContext, null), 3, null);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.byd.lite.trip.TripCloud$refreshInBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TripCloud.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.byd.lite.trip.TripCloud$refreshInBackground$1", f = "TripCloud.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    static final class C03471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        final /* synthetic */ String $session;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03471(String str, Context context, Continuation<? super C03471> continuation) {
            super(2, continuation);
            this.$session = str;
            this.$app = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03471(this.$session, this.$app, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CloudProvider cloudProvider = new CloudProvider(this.$session);
                    Context context = this.$app;
                    Intrinsics.checkNotNull(context);
                    this.label = 1;
                    if (cloudProvider.loadLatest(context, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (RecentTripSource.INSTANCE.getProvider$main() != null) {
                    RecentTripSource.refresh();
                }
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void loginDialog(final Context context, final CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        int i = (int) (20.0f * linearLayout.getResources().getDisplayMetrics().density);
        linearLayout.setPadding(i, 0, i, 0);
        final EditText editText = new EditText(context);
        editText.setHint("云端账号");
        editText.setInputType(33);
        editText.setImportantForAutofill(2);
        final EditText editText2 = new EditText(context);
        editText2.setHint("云端密码");
        editText2.setInputType(129);
        editText2.setImportantForAutofill(2);
        linearLayout.addView(editText);
        linearLayout.addView(editText2);
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setTitle("登录行程云端").setMessage("账号和密码仅用于登录，不保存在本机；登录会话加密保存在本机，会话失效后需重新登录。").setView(linearLayout).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.byd.lite.trip.TripCloud.0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                TripCloud.loginDialog$lambda$3(editText2, dialogInterface, i2);
            }
        }).setPositiveButton("登录", (DialogInterface.OnClickListener) null).create();
        alertDialogCreate.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.byd.lite.trip.TripCloud.1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                TripCloud.loginDialog$lambda$4(editText2, dialogInterface);
            }
        });
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.byd.lite.trip.TripCloud.2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                TripCloud.loginDialog$lambda$6(alertDialogCreate, editText, editText2, context, scope, dialogInterface);
            }
        });
        alertDialogCreate.show();
    }

    static final void loginDialog$lambda$3(EditText editText, DialogInterface dialogInterface, int i) {
        editText.getText().clear();
    }

    static final void loginDialog$lambda$4(EditText editText, DialogInterface dialogInterface) {
        editText.getText().clear();
    }

    static final void loginDialog$lambda$6(final AlertDialog alertDialog, final EditText editText, final EditText editText2, final Context context, final CoroutineScope coroutineScope, DialogInterface dialogInterface) {
        alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.byd.lite.trip.TripCloud.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TripCloud.loginDialog$lambda$6$lambda$5(editText, editText2, context, alertDialog, coroutineScope, view);
            }
        });
    }

    static final void loginDialog$lambda$6$lambda$5(EditText editText, EditText editText2, Context context, AlertDialog alertDialog, CoroutineScope coroutineScope, View view) {
        if (busy) {
            return;
        }
        String string = StringsKt.trim((CharSequence) editText.getText().toString()).toString();
        String string2 = editText2.getText().toString();
        if (string.length() == 0 || string2.length() == 0) {
            Toast.makeText(context, "请输入账号和密码", 0).show();
            return;
        }
        editText2.getText().clear();
        alertDialog.dismiss();
        int i = generation + 1;
        generation = i;
        busy = true;
        Toast.makeText(context, "正在登录行程云端", 0).show();
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TripCloud$loginDialog$2$1$1(i, context, string, string2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HttpURLConnection connection(String path) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(BASE + path).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setConnectTimeout(12000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setUseCaches(false);
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String body(HttpURLConnection c) throws IOException {
        InputStream inputStream = c.getInputStream();
        try {
            InputStream inputStream2 = inputStream;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream2.read(bArr);
                if (i >= 0) {
                    if (byteArrayOutputStream.size() + i > 1048576) {
                        throw new IllegalStateException("response too large");
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(inputStream, null);
                    Intrinsics.checkNotNull(byteArray);
                    return new String(byteArray, Charsets.UTF_8);
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String login(String username, String password) throws IOException {
        int i;
        HttpURLConnection httpURLConnectionConnection = connection("/api/auth/login");
        try {
            httpURLConnectionConnection.setRequestMethod("POST");
            httpURLConnectionConnection.setDoOutput(true);
            httpURLConnectionConnection.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            String string = new JSONObject().put(HintConstants.AUTOFILL_HINT_USERNAME, username).put(HintConstants.AUTOFILL_HINT_PASSWORD, password).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            httpURLConnectionConnection.setFixedLengthStreamingMode(bytes.length);
            OutputStream outputStream = httpURLConnectionConnection.getOutputStream();
            try {
                outputStream.write(bytes);
                Unit unit = Unit.INSTANCE;
                Object obj = null;
                CloseableKt.closeFinally(outputStream, null);
                int responseCode = httpURLConnectionConnection.getResponseCode();
                if (200 > responseCode || responseCode >= 300) {
                    throw new IllegalStateException("login failed");
                }
                Set<Map.Entry<String, List<String>>> setEntrySet = httpURLConnectionConnection.getHeaderFields().entrySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : setEntrySet) {
                    String str = (String) ((Map.Entry) obj2).getKey();
                    if (str != null && StringsKt.equals(str, "Set-Cookie", true)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    List listEmptyList = (List) ((Map.Entry) it.next()).getValue();
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    CollectionsKt.addAll(arrayList2, listEmptyList);
                }
                ArrayList<String> arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                for (String str2 : arrayList3) {
                    Intrinsics.checkNotNull(str2);
                    arrayList4.add(StringsKt.trim((CharSequence) StringsKt.substringBefore$default(str2, ';', (String) null, 2, (Object) null)).toString());
                }
                Iterator it2 = arrayList4.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (StringsKt.startsWith$default((String) next, "byd_token=", false, 2, (Object) null)) {
                        obj = next;
                        break;
                    }
                }
                String str3 = (String) obj;
                if (str3 == null) {
                    throw new IllegalStateException("missing session");
                }
                if (str3.length() <= 4096) {
                    String str4 = str3;
                    for (i = 0; i < str4.length(); i++) {
                        char cCharAt = str4.charAt(i);
                        if (cCharAt != '\r' && cCharAt != '\n') {
                        }
                    }
                    if (!Intrinsics.areEqual(str3, "byd_token=")) {
                        httpURLConnectionConnection.disconnect();
                        return str3;
                    }
                }
                throw new IllegalStateException("invalid session");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            httpURLConnectionConnection.disconnect();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TripCloud.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/byd/lite/trip/TripCloud$CloudProvider;", "Lcom/byd/lite/trip/RecentTripProvider;", "session", "", "<init>", "(Ljava/lang/String;)V", "loadLatest", "Lcom/byd/lite/trip/RecentTrip;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadRoute", "", "Lcom/byd/lite/trip/RoutePoint;", "tripId", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class CloudProvider implements RecentTripProvider {
        private final String session;

        public CloudProvider(String session) {
            Intrinsics.checkNotNullParameter(session, "session");
            this.session = session;
        }

        /* JADX WARN: Code duplicated, block: B:120:0x02c2  */
        /* JADX WARN: Code duplicated, block: B:125:0x02dc  */
        /* JADX WARN: Code duplicated, block: B:130:0x02f4  */
        /* JADX WARN: Code duplicated, block: B:133:0x02fc  */
        /* JADX WARN: Code duplicated, block: B:160:0x0384  */
        /* JADX WARN: Code duplicated, block: B:84:0x0224  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v29 */
        /* JADX WARN: Type inference failed for: r0v30 */
        /* JADX WARN: Type inference failed for: r0v35 */
        /* JADX WARN: Type inference failed for: r29v0 */
        /* JADX WARN: Type inference failed for: r29v1, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r29v2 */
        /* JADX WARN: Type inference failed for: r30v2, types: [com.byd.lite.trip.BatteryHistory] */
        /* JADX WARN: Type inference failed for: r31v0 */
        /* JADX WARN: Type inference failed for: r31v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r31v3 */
        /* JADX WARN: Type inference failed for: r33v0 */
        /* JADX WARN: Type inference failed for: r33v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r33v2 */
        /* JADX WARN: Type inference failed for: r34v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r36v0 */
        /* JADX WARN: Type inference failed for: r36v1, types: [com.byd.lite.trip.RangeEstimator$Result] */
        /* JADX WARN: Type inference failed for: r36v2 */
        /* JADX WARN: Type inference failed for: r37v0 */
        /* JADX WARN: Type inference failed for: r37v1, types: [java.lang.Double] */
        /* JADX WARN: Type inference failed for: r37v2 */
        /* JADX WARN: Type inference failed for: r38v0 */
        /* JADX WARN: Type inference failed for: r38v1, types: [java.lang.Double] */
        /* JADX WARN: Type inference failed for: r38v2 */
        /* JADX WARN: Type inference failed for: r39v0 */
        /* JADX WARN: Type inference failed for: r39v1, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r39v2 */
        /* JADX WARN: Type inference failed for: r41v0 */
        /* JADX WARN: Type inference failed for: r41v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r41v2 */
        /* JADX WARN: Type inference failed for: r43v0 */
        /* JADX WARN: Type inference failed for: r43v1, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r43v2 */
        /* JADX WARN: Type inference failed for: r44v0 */
        /* JADX WARN: Type inference failed for: r44v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r44v2 */
        /* JADX WARN: Type inference failed for: r6v16, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v23 */
        /* JADX WARN: Type inference failed for: r6v24 */
        /* JADX WARN: Type inference failed for: r6v29 */
        /* JADX WARN: Type inference failed for: r6v30 */
        /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r8v18 */
        /* JADX WARN: Type inference failed for: r8v19 */
        /* JADX WARN: Type inference failed for: r8v20 */
        /* JADX WARN: Type inference failed for: r8v22, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r8v23 */
        /* JADX WARN: Type inference failed for: r8v24 */
        /* JADX WARN: Type inference failed for: r8v25 */
        /* JADX WARN: Type inference failed for: r8v26 */
        @Override // com.byd.lite.trip.RecentTripProvider
        public Object loadLatest(Context context, Continuation<? super RecentTrip> continuation) throws IOException {
            Object next;
            Double d;
            double d2;
            Double dBoxDouble;
            Double d3;
            ?? r6;
            ?? r36;
            ?? r8;
            ?? r37;
            ?? r38;
            ?? r39;
            ?? r43;
            ?? r33;
            ?? r44;
            String string;
            ?? r0;
            ?? r9;
            ?? r7;
            HttpURLConnection httpURLConnectionConnection = TripCloud.INSTANCE.connection("/api/trips?limit=3&offset=0");
            try {
                httpURLConnectionConnection.setRequestMethod("GET");
                httpURLConnectionConnection.setRequestProperty("Cookie", this.session);
                if (httpURLConnectionConnection.getResponseCode() == 401 || httpURLConnectionConnection.getResponseCode() == 403) {
                    throw new AuthExpired();
                }
                int responseCode = httpURLConnectionConnection.getResponseCode();
                if (200 > responseCode || responseCode >= 300) {
                    throw new IllegalStateException("trip query failed");
                }
                JSONArray jSONArray = new JSONObject(TripCloud.INSTANCE.body(httpURLConnectionConnection)).getJSONArray("trips");
                if (jSONArray.length() == 0) {
                    httpURLConnectionConnection.disconnect();
                    return null;
                }
                IntRange intRangeUntil = RangesKt.until(0, jSONArray.length());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    arrayList.add(jSONArray.getJSONObject(((IntIterator) it).nextInt()));
                }
                ArrayList arrayList2 = arrayList;
                for (JSONObject jSONObject : CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.byd.lite.trip.TripCloud$CloudProvider$loadLatest$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Long time = TripCloud.INSTANCE.parseTime(((JSONObject) t).opt("end_at"));
                        Long lValueOf = Long.valueOf(time != null ? time.longValue() : Long.MIN_VALUE);
                        Long time2 = TripCloud.INSTANCE.parseTime(((JSONObject) t2).opt("end_at"));
                        return ComparisonsKt.compareValues(lValueOf, Long.valueOf(time2 != null ? time2.longValue() : Long.MIN_VALUE));
                    }
                })) {
                    String strOptString = jSONObject.optString("vin", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String string2 = StringsKt.trim((CharSequence) strOptString).toString();
                    Long time = TripCloud.INSTANCE.parseTime(jSONObject.opt("start_at"));
                    Long time2 = TripCloud.INSTANCE.parseTime(jSONObject.opt("end_at"));
                    double dOptDouble = jSONObject.optDouble("distance_m", Double.NaN) / 1000.0d;
                    if (time != null && time2 != null && !Double.isInfinite(dOptDouble) && !Double.isNaN(dOptDouble)) {
                        RangeDisplay.trip(context, string2, time.longValue(), time2.longValue(), dOptDouble);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        d = null;
                        Long time3 = TripCloud.INSTANCE.parseTime(((JSONObject) next).opt("start_at"));
                        long jLongValue = time3 != null ? time3.longValue() : Long.MIN_VALUE;
                        do {
                            Object next2 = it2.next();
                            Long time4 = TripCloud.INSTANCE.parseTime(((JSONObject) next2).opt("start_at"));
                            long jLongValue2 = time4 != null ? time4.longValue() : Long.MIN_VALUE;
                            if (jLongValue < jLongValue2) {
                                next = next2;
                                jLongValue = jLongValue2;
                            }
                        } while (it2.hasNext());
                    } else {
                        d = null;
                    }
                } else {
                    next = null;
                    d = null;
                }
                JSONObject jSONObject2 = (JSONObject) next;
                if (jSONObject2 == null) {
                    httpURLConnectionConnection.disconnect();
                    return d;
                }
                Long time5 = TripCloud.INSTANCE.parseTime(jSONObject2.opt("start_at"));
                Long time6 = TripCloud.INSTANCE.parseTime(jSONObject2.opt("end_at"));
                if (jSONObject2.isNull("distance_m")) {
                    dBoxDouble = d;
                    d2 = 0.0d;
                } else {
                    d2 = 0.0d;
                    dBoxDouble = Boxing.boxDouble(jSONObject2.optDouble("distance_m", Double.NaN));
                    double dDoubleValue = dBoxDouble.doubleValue();
                    if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue) || dDoubleValue < 0.0d) {
                        dBoxDouble = d;
                    }
                }
                ?? BoxInt = (time5 == null || time6 == null || time6.longValue() < time5.longValue() || (time6.longValue() - time5.longValue()) / DurationKt.MILLIS_IN_MINUTE > SieveCacheKt.NodeLinkMask) ? d : Boxing.boxInt((int) ((time6.longValue() - time5.longValue()) / DurationKt.MILLIS_IN_MINUTE));
                String strOptString2 = jSONObject2.optString("vin", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                ?? string3 = StringsKt.trim((CharSequence) strOptString2).toString();
                ?? Matches = new Regex("[A-HJ-NPR-Z0-9]{17}").matches((CharSequence) string3);
                ?? r31 = Matches != 0 ? string3 : d;
                Double dBoxDouble2 = dBoxDouble != null ? Boxing.boxDouble(dBoxDouble.doubleValue() / 1000.0d) : d;
                if (jSONObject2.isNull("max_speed")) {
                    d3 = d;
                } else {
                    Double dBoxDouble3 = Boxing.boxDouble(jSONObject2.optDouble("max_speed", Double.NaN));
                    double dDoubleValue2 = dBoxDouble3.doubleValue();
                    if (Double.isInfinite(dDoubleValue2) || Double.isNaN(dDoubleValue2) || dDoubleValue2 < d2) {
                        d3 = d;
                    } else {
                        d3 = dBoxDouble3;
                    }
                }
                if (r31 == 0 || time5 == null || time6 == null || time6.longValue() <= time5.longValue() || time6.longValue() > System.currentTimeMillis() || dBoxDouble2 == null) {
                    Double d4 = d;
                    r6 = r31;
                    r36 = d4;
                    r8 = d4;
                } else {
                    try {
                        try {
                            BatteryHistory batteryHistory = new BatteryHistory(context);
                            try {
                                RangeEstimator.Result resultEstimate = batteryHistory.estimate(r31, time5.longValue(), time6.longValue(), dBoxDouble2.doubleValue());
                                r7 = r31;
                                ?? r10 = d;
                                AutoCloseableKt.closeFinally(batteryHistory, r10);
                                r0 = resultEstimate;
                                r9 = r10;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AutoCloseableKt.closeFinally(batteryHistory, th);
                                    throw th2;
                                }
                            }
                        } catch (Exception unused) {
                            r0 = Matches;
                            r7 = string3;
                            r9 = Matches;
                        }
                    } catch (Exception unused2) {
                        Matches = d;
                        string3 = r31;
                        r0 = Matches;
                        r7 = string3;
                        r9 = Matches;
                    }
                    r36 = r0;
                    r6 = r7;
                    r8 = r9;
                }
                if (r6 != 0) {
                    Double dBoxDouble4 = Boxing.boxDouble(RangeDisplay.avgFor(r6));
                    if (dBoxDouble4.doubleValue() > d2) {
                        r37 = dBoxDouble4;
                    } else {
                        r37 = r8;
                    }
                } else {
                    r37 = r8;
                }
                if (r6 != 0) {
                    Double dBoxDouble5 = Boxing.boxDouble(RangeDisplay.remainingFor(r6));
                    if (dBoxDouble5.doubleValue() > d2) {
                        r38 = dBoxDouble5;
                    } else {
                        r38 = r8;
                    }
                } else {
                    r38 = r8;
                }
                if (r6 != 0) {
                    Integer numBoxInt = Boxing.boxInt(RangeDisplay.socFor(r6));
                    if (numBoxInt.intValue() >= 0) {
                        r39 = numBoxInt;
                    } else {
                        r39 = r8;
                    }
                } else {
                    r39 = r8;
                }
                if (jSONObject2.isNull("point_count")) {
                    r43 = r8;
                } else {
                    Integer numBoxInt2 = Boxing.boxInt(jSONObject2.optInt("point_count", -1));
                    if (numBoxInt2.intValue() >= 0) {
                        r43 = numBoxInt2;
                    } else {
                        r43 = r8;
                    }
                }
                if (r6 != 0) {
                    String strVehicleName = TripCloud.INSTANCE.vehicleName(this.session, r6);
                    if (strVehicleName == null) {
                        strVehicleName = "…" + StringsKt.takeLast((String) r6, 6);
                    }
                    r33 = strVehicleName;
                } else {
                    r33 = r8;
                }
                boolean z = jSONObject2.has("end_at") && jSONObject2.isNull("end_at");
                String strOptString3 = jSONObject2.optString("end_reason", "");
                Intrinsics.checkNotNull(strOptString3);
                ?? r41 = !StringsKt.isBlank(strOptString3) ? strOptString3 : r8;
                Object objOpt = jSONObject2.opt("id");
                if (objOpt == null || (string = objOpt.toString()) == null) {
                    r44 = r8;
                } else if (new Regex("[0-9]{1,19}").matches(string)) {
                    r44 = string;
                } else {
                    r44 = r8;
                }
                RecentTrip recentTrip = new RecentTrip(time5, time6, dBoxDouble2, BoxInt, null, null, null, r33, r6, null, r36, r37, r38, r39, z, r41, d3, r43, r44, 624, null);
                httpURLConnectionConnection.disconnect();
                return recentTrip;
            } catch (Throwable th3) {
                httpURLConnectionConnection.disconnect();
                throw th3;
            }
        }

        @Override // com.byd.lite.trip.RecentTripProvider
        public Object loadRoute(Context context, String str, Continuation<? super List<RoutePoint>> continuation) throws IOException {
            int i;
            if (!new Regex("[0-9]{1,19}").matches(str)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            HttpURLConnection httpURLConnectionConnection = TripCloud.INSTANCE.connection("/api/trips/" + str);
            try {
                httpURLConnectionConnection.setRequestMethod("GET");
                httpURLConnectionConnection.setRequestProperty("Cookie", this.session);
                if (httpURLConnectionConnection.getResponseCode() == 401 || httpURLConnectionConnection.getResponseCode() == 403) {
                    throw new AuthExpired();
                }
                int responseCode = httpURLConnectionConnection.getResponseCode();
                if (200 > responseCode || responseCode >= 300) {
                    throw new IllegalStateException("route query failed");
                }
                JSONArray jSONArray = new JSONObject(TripCloud.INSTANCE.body(httpURLConnectionConnection)).getJSONArray("points");
                Iterable iterableUntil = RangesKt.until(0, jSONArray.length());
                if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = iterableUntil.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (loadRoute$point(jSONArray, ((IntIterator) it).nextInt()) != null && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                int iMin = Math.min(i, 1000);
                if (iMin == 0) {
                    List listEmptyList = CollectionsKt.emptyList();
                    httpURLConnectionConnection.disconnect();
                    return listEmptyList;
                }
                ArrayList arrayList = new ArrayList(iMin);
                int length = jSONArray.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    RoutePoint routePointLoadRoute$point = loadRoute$point(jSONArray, i3);
                    if (routePointLoadRoute$point != null) {
                        int size = iMin == 1 ? 0 : (int) ((((long) arrayList.size()) * ((long) (i - 1))) / ((long) (iMin - 1)));
                        if (arrayList.size() < iMin && i2 == size) {
                            arrayList.add(routePointLoadRoute$point);
                        }
                        i2++;
                    }
                }
                httpURLConnectionConnection.disconnect();
                return arrayList;
            } catch (Throwable th) {
                httpURLConnectionConnection.disconnect();
                throw th;
            }
        }

        private static final RoutePoint loadRoute$point(JSONArray jSONArray, int i) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            double dOptDouble = jSONObjectOptJSONObject.optDouble("lat", Double.NaN);
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble("lng", Double.NaN);
            if (Double.isInfinite(dOptDouble) || Double.isNaN(dOptDouble) || Double.isInfinite(dOptDouble2) || Double.isNaN(dOptDouble2) || -90.0d > dOptDouble || dOptDouble > 90.0d || -180.0d > dOptDouble2 || dOptDouble2 > 180.0d || (dOptDouble == 0.0d && dOptDouble2 == 0.0d)) {
                return null;
            }
            return new RoutePoint(dOptDouble, dOptDouble2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String vehicleName(String session, String vin) throws IOException {
        HttpURLConnection httpURLConnectionConnection = connection("/api/vehicles");
        try {
            httpURLConnectionConnection.setRequestMethod("GET");
            httpURLConnectionConnection.setRequestProperty("Cookie", session);
            int responseCode = httpURLConnectionConnection.getResponseCode();
            if (200 > responseCode || responseCode >= 300) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(body(httpURLConnectionConnection));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && Intrinsics.areEqual(jSONObjectOptJSONObject.optString("vin", ""), vin)) {
                    String[] strArr = {"plate", "model", "label"};
                    for (int i2 = 0; i2 < 3; i2++) {
                        String strOptString = jSONObjectOptJSONObject.optString(strArr[i2], "");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String string = StringsKt.trim((CharSequence) strOptString).toString();
                        if (string.length() > 0 && !Intrinsics.areEqual(string, "null")) {
                            return string;
                        }
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        } finally {
            httpURLConnectionConnection.disconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Long parseTime(Object value) {
        if (value == null || Intrinsics.areEqual(value, JSONObject.NULL)) {
            return null;
        }
        String string = StringsKt.trim((CharSequence) value.toString()).toString();
        Double doubleOrNull = StringsKt.toDoubleOrNull(string);
        if (doubleOrNull != null) {
            double dDoubleValue = doubleOrNull.doubleValue();
            if (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue) || dDoubleValue <= 0.0d || dDoubleValue >= 1.0E14d) {
                doubleOrNull = null;
            }
            if (doubleOrNull != null) {
                double dDoubleValue2 = doubleOrNull.doubleValue();
                if (dDoubleValue2 < 1.0E11d) {
                    dDoubleValue2 *= 1000.0d;
                }
                return Long.valueOf((long) dDoubleValue2);
            }
        }
        try {
            try {
                return Long.valueOf(Instant.parse(string).toEpochMilli());
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return Long.valueOf(OffsetDateTime.parse(string).toInstant().toEpochMilli());
        }
    }
}
