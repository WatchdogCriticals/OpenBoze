/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.ParseResults
 *  net.minecraft.commands.SharedSuggestionProvider
 */
package dev.boze.client.gui.components;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import dev.boze.api.addon.AddonDispatcher;
import dev.boze.client.command.commands.ActivateCommand;
import dev.boze.client.command.commands.AddonsCommand;
import dev.boze.client.command.commands.AutoCraftCommand;
import dev.boze.client.command.commands.AutoCrystalCommand;
import dev.boze.client.command.commands.AutoPilotCommand;
import dev.boze.client.command.commands.BaritoneCommand;
import dev.boze.client.command.commands.BindCommand;
import dev.boze.client.command.commands.BindsCommand;
import dev.boze.client.command.commands.BreadcrumbsCommand;
import dev.boze.client.command.commands.ChatPrefixCommand;
import dev.boze.client.command.commands.ChestStealerCommand;
import dev.boze.client.command.commands.ColorsCommand;
import dev.boze.client.command.commands.CommandsCommand;
import dev.boze.client.command.commands.ConfigCommand;
import dev.boze.client.command.commands.CopyCommand;
import dev.boze.client.command.commands.DeactivateCommand;
import dev.boze.client.command.commands.DeathCoordsCommand;
import dev.boze.client.command.commands.DebugCommand;
import dev.boze.client.command.commands.DesyncBlockCommand;
import dev.boze.client.command.commands.DisableCommand;
import dev.boze.client.command.commands.DisconnectCommand;
import dev.boze.client.command.commands.DrawnCommand;
import dev.boze.client.command.commands.DropCommand;
import dev.boze.client.command.commands.EnableCommand;
import dev.boze.client.command.commands.FakePlayerCommand;
import dev.boze.client.command.commands.FlyToCommand;
import dev.boze.client.command.commands.FolderCommand;
import dev.boze.client.command.commands.FriendsCommand;
import dev.boze.client.command.commands.FriendsCommand2;
import dev.boze.client.command.commands.FriendsCommand3;
import dev.boze.client.command.commands.HClipCommand;
import dev.boze.client.command.commands.InvCleanerCommand;
import dev.boze.client.command.commands.InvPeekCommand;
import dev.boze.client.command.commands.LoadAltCommand;
import dev.boze.client.command.commands.LoadCommand;
import dev.boze.client.command.commands.LocatePlayerCommand;
import dev.boze.client.command.commands.ModeLockCommand;
import dev.boze.client.command.commands.ModeLockCommand2;
import dev.boze.client.command.commands.MsLoginCommand;
import dev.boze.client.command.commands.NameMCCommand;
import dev.boze.client.command.commands.NewChunksCommand;
import dev.boze.client.command.commands.NotifyCommand;
import dev.boze.client.command.commands.NukerCommand;
import dev.boze.client.command.commands.OnlineCommand;
import dev.boze.client.command.commands.PacketCancellerCommand;
import dev.boze.client.command.commands.PaperClipCommand;
import dev.boze.client.command.commands.PeekCommand;
import dev.boze.client.command.commands.PitchCommand;
import dev.boze.client.command.commands.PluginsCommand;
import dev.boze.client.command.commands.PrefixCommand;
import dev.boze.client.command.commands.PresetCommand;
import dev.boze.client.command.commands.PreviewCommand;
import dev.boze.client.command.commands.PreviewCommand2;
import dev.boze.client.command.commands.PreviewCommand3;
import dev.boze.client.command.commands.RPCCommand;
import dev.boze.client.command.commands.RPVisualsCommand;
import dev.boze.client.command.commands.ReloadSoundsCommand;
import dev.boze.client.command.commands.RelogCommand;
import dev.boze.client.command.commands.RenameCommand;
import dev.boze.client.command.commands.ResetCommand;
import dev.boze.client.command.commands.RotationLockCommand;
import dev.boze.client.command.commands.SaveMapCommand;
import dev.boze.client.command.commands.ScaffoldCommand;
import dev.boze.client.command.commands.SearchCommand;
import dev.boze.client.command.commands.ServerCommand;
import dev.boze.client.command.commands.ServerConfigCommand;
import dev.boze.client.command.commands.ServerMacroCommand;
import dev.boze.client.command.commands.SetCommand;
import dev.boze.client.command.commands.ShareAltCommand;
import dev.boze.client.command.commands.StickyTargetsCommand;
import dev.boze.client.command.commands.SuffixCommand;
import dev.boze.client.command.commands.TPCommand;
import dev.boze.client.command.commands.ToggleCommand;
import dev.boze.client.command.commands.VClipCommand;
import dev.boze.client.command.commands.WatermarkCommand;
import dev.boze.client.command.commands.WaypointsCommand;
import dev.boze.client.command.commands.WelcomerCommand;
import dev.boze.client.command.commands.XRayCommand;
import dev.boze.client.command.commands.YawCommand;
import dev.boze.client.core.ZkmStringPool;
import dev.boze.client.gui.components.ClientComponent4;
import dev.boze.client.utils.BaritoneBlockHelper;
import dev.boze.client.utils.access.MinecraftAccessor;
import dev.boze.client.utils.data.ClientData47;
import dev.boze.client.utils.data.VersionInfo;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.commands.SharedSuggestionProvider;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ClientComponent6
implements MinecraftAccessor {
    private final CommandDispatcher a = AddonDispatcher.dispatcher;
    private final SharedSuggestionProvider b = new ClientData47(l);
    private final List c = new ArrayList();
    private final Map d = new HashMap();
    private static final long e = 3416002576234L;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] var1_1) {
        block20: {
            block19: {
                block17: {
                    block18: {
                        var2_2 = (Long)var1_1[0];
                        var4_3 = (var2_2 = ClientComponent6.e ^ var2_2) ^ 54896552398682L;
                        v0 = ZkmStringPool.a("r", (long)-4110379360938701130L, (long)var2_2);
                        v1 = new Object[2];
                        v1[1] = new AddonsCommand();
                        v1[0] = var4_3;
                        this.d(v1);
                        v2 = new Object[2];
                        v2[1] = AutoCrystalCommand.f;
                        v2[0] = var4_3;
                        this.d(v2);
                        var6_4 = v0;
                        
                        v3 = BaritoneBlockHelper.a();
                        if (var6_4 == false) break block17;
                    
                        {
                            if (!v3) break block18;
                        }
                        v6 = new Object[2];
                        v6[1] = new BaritoneCommand();
                        v6[0] = var4_3;
                        this.d(v6);
                    }
                    
                    v7 = new Object[2];
                    v7[1] = new BindCommand();
                    v7[0] = var4_3;
                    this.d(v7);
                    v8 = new Object[2];
                    v8[1] = new BindsCommand();
                    v8[0] = var4_3;
                    this.d(v8);
                    v9 = new Object[2];
                    v9[1] = new BreadcrumbsCommand();
                    v9[0] = var4_3;
                    this.d(v9);
                    v10 = new Object[2];
                    v10[1] = new CommandsCommand();
                    v10[0] = var4_3;
                    this.d(v10);
                    v11 = new Object[2];
                    v11[1] = new PresetCommand();
                    v11[0] = var4_3;
                    this.d(v11);
                    v12 = new Object[2];
                    v12[1] = new CopyCommand();
                    v12[0] = var4_3;
                    this.d(v12);
                    v13 = new Object[2];
                    v13[1] = new DeathCoordsCommand();
                    v13[0] = var4_3;
                    this.d(v13);
                    v14 = new Object[2];
                    v14[1] = new DesyncBlockCommand();
                    v14[0] = var4_3;
                    this.d(v14);
                    v15 = new Object[2];
                    v15[1] = new DisconnectCommand();
                    v15[0] = var4_3;
                    this.d(v15);
                    v16 = var6_4;
                    if (var2_2 >= 0L) {
                        if (v16 == false) break block19;
                        v3 = VersionInfo.b;
                    }
                    ** GOTO lbl509
                
                }
                
                if (v3) {
                    v18 = new Object[2];
                    v18[1] = new DebugCommand();
                    v18[0] = var4_3;
                    this.d(v18);
                }
            
                v20 = new Object[2];
                v20[1] = new DrawnCommand();
                v20[0] = var4_3;
                this.d(v20);
                v21 = new Object[2];
                v21[1] = new DropCommand();
                v21[0] = var4_3;
                this.d(v21);
                v22 = new Object[2];
                v22[1] = new FakePlayerCommand();
                v22[0] = var4_3;
                this.d(v22);
                v23 = new Object[2];
                v23[1] = new NotifyCommand();
                v23[0] = var4_3;
                this.d(v23);
                v24 = new Object[2];
                v24[1] = new OnlineCommand();
                v24[0] = var4_3;
                this.d(v24);
                v25 = new Object[2];
                v25[1] = new HClipCommand();
                v25[0] = var4_3;
                this.d(v25);
                v26 = new Object[2];
                v26[1] = new PrefixCommand();
                v26[0] = var4_3;
                this.d(v26);
                v27 = new Object[2];
                v27[1] = new RenameCommand();
                v27[0] = var4_3;
                this.d(v27);
                v28 = new Object[2];
                v28[1] = new ToggleCommand();
                v28[0] = var4_3;
                this.d(v28);
                v29 = new Object[2];
                v29[1] = new EnableCommand();
                v29[0] = var4_3;
                this.d(v29);
                v30 = new Object[2];
                v30[1] = new DisableCommand();
                v30[0] = var4_3;
                this.d(v30);
                v31 = new Object[2];
                v31[1] = new VClipCommand();
                v31[0] = var4_3;
                this.d(v31);
                v32 = new Object[2];
                v32[1] = new WatermarkCommand();
                v32[0] = var4_3;
                this.d(v32);
                v33 = new Object[2];
                v33[1] = new LocatePlayerCommand();
                v33[0] = var4_3;
                this.d(v33);
                v34 = new Object[2];
                v34[1] = new NameMCCommand();
                v34[0] = var4_3;
                this.d(v34);
                v35 = new Object[2];
                v35[1] = new ReloadSoundsCommand();
                v35[0] = var4_3;
                this.d(v35);
                v36 = new Object[2];
                v36[1] = new RelogCommand();
                v36[0] = var4_3;
                this.d(v36);
                v37 = new Object[2];
                v37[1] = new MsLoginCommand();
                v37[0] = var4_3;
                this.d(v37);
                v38 = new Object[2];
                v38[1] = new ShareAltCommand();
                v38[0] = var4_3;
                this.d(v38);
                v39 = new Object[2];
                v39[1] = new LoadAltCommand();
                v39[0] = var4_3;
                this.d(v39);
                v40 = new Object[2];
                v40[1] = new ModeLockCommand();
                v40[0] = var4_3;
                this.d(v40);
                v41 = new Object[2];
                v41[1] = new FolderCommand();
                v41[0] = var4_3;
                this.d(v41);
                v42 = new Object[2];
                v42[1] = new SaveMapCommand();
                v42[0] = var4_3;
                this.d(v42);
                v43 = new Object[2];
                v43[1] = new InvPeekCommand();
                v43[0] = var4_3;
                this.d(v43);
                v44 = new Object[2];
                v44[1] = new PeekCommand();
                v44[0] = var4_3;
                this.d(v44);
                v45 = new Object[2];
                v45[1] = new PitchCommand();
                v45[0] = var4_3;
                this.d(v45);
                v46 = new Object[2];
                v46[1] = new ActivateCommand();
                v46[0] = var4_3;
                this.d(v46);
                v47 = new Object[2];
                v47[1] = new DeactivateCommand();
                v47[0] = var4_3;
                this.d(v47);
                v48 = new Object[2];
                v48[1] = new LoadCommand();
                v48[0] = var4_3;
                this.d(v48);
                v49 = new Object[2];
                v49[1] = new PreviewCommand2();
                v49[0] = var4_3;
                this.d(v49);
                v50 = new Object[2];
                v50[1] = new PreviewCommand();
                v50[0] = var4_3;
                this.d(v50);
                v51 = new Object[2];
                v51[1] = new PreviewCommand3();
                v51[0] = var4_3;
                this.d(v51);
                v52 = new Object[2];
                v52[1] = new ResetCommand();
                v52[0] = var4_3;
                this.d(v52);
                v53 = new Object[2];
                v53[1] = new AutoPilotCommand();
                v53[0] = var4_3;
                this.d(v53);
                v54 = new Object[2];
                v54[1] = new FlyToCommand();
                v54[0] = var4_3;
                this.d(v54);
                v55 = new Object[2];
                v55[1] = new TPCommand();
                v55[0] = var4_3;
                this.d(v55);
                v56 = new Object[2];
                v56[1] = new PaperClipCommand();
                v56[0] = var4_3;
                this.d(v56);
                v57 = new Object[2];
                v57[1] = new PluginsCommand();
                v57[0] = var4_3;
                this.d(v57);
                v58 = new Object[2];
                v58[1] = new ColorsCommand();
                v58[0] = var4_3;
                this.d(v58);
                v59 = new Object[2];
                v59[1] = new ServerCommand();
                v59[0] = var4_3;
                this.d(v59);
                v60 = new Object[2];
                v60[1] = new StickyTargetsCommand();
                v60[0] = var4_3;
                this.d(v60);
                v61 = new Object[2];
                v61[1] = new YawCommand();
                v61[0] = var4_3;
                this.d(v61);
                v62 = new Object[2];
                v62[1] = new ModeLockCommand2();
                v62[0] = var4_3;
                this.d(v62);
                v63 = new Object[2];
                v63[1] = new SetCommand();
                v63[0] = var4_3;
                this.d(v63);
                v64 = new Object[2];
                v64[1] = new AutoCraftCommand();
                v64[0] = var4_3;
                this.d(v64);
                v65 = new Object[2];
                v65[1] = new FriendsCommand2();
                v65[0] = var4_3;
                this.d(v65);
                v66 = new Object[2];
                v66[1] = new FriendsCommand3();
                v66[0] = var4_3;
                this.d(v66);
                v67 = new Object[2];
                v67[1] = new FriendsCommand();
                v67[0] = var4_3;
                this.d(v67);
                v68 = new Object[2];
                v68[1] = new ConfigCommand();
                v68[0] = var4_3;
                this.d(v68);
                v69 = new Object[2];
                v69[1] = new SearchCommand();
                v69[0] = var4_3;
                this.d(v69);
                v70 = new Object[2];
                v70[1] = new XRayCommand();
                v70[0] = var4_3;
                this.d(v70);
                v71 = new Object[2];
                v71[1] = new NukerCommand();
                v71[0] = var4_3;
                this.d(v71);
                v72 = new Object[2];
                v72[1] = new ScaffoldCommand();
                v72[0] = var4_3;
                this.d(v72);
                v73 = new Object[2];
                v73[1] = new WaypointsCommand();
                v73[0] = var4_3;
                this.d(v73);
                v74 = new Object[2];
                v74[1] = new ChestStealerCommand();
                v74[0] = var4_3;
                this.d(v74);
                v75 = new Object[2];
                v75[1] = new InvCleanerCommand();
                v75[0] = var4_3;
                this.d(v75);
                v76 = new Object[2];
                v76[1] = new ChatPrefixCommand();
                v76[0] = var4_3;
                this.d(v76);
                v77 = new Object[2];
                v77[1] = new PacketCancellerCommand();
                v77[0] = var4_3;
                this.d(v77);
                v78 = new Object[2];
                v78[1] = new NewChunksCommand();
                v78[0] = var4_3;
                this.d(v78);
                v79 = new Object[2];
                v79[1] = new RotationLockCommand();
                v79[0] = var4_3;
                this.d(v79);
                v80 = new Object[2];
                v80[1] = new RPVisualsCommand();
                v80[0] = var4_3;
                this.d(v80);
                v81 = new Object[2];
                v81[1] = new ServerConfigCommand();
                v81[0] = var4_3;
                this.d(v81);
                v82 = new Object[2];
                v82[1] = new ServerMacroCommand();
                v82[0] = var4_3;
                this.d(v82);
                v83 = new Object[2];
                v83[1] = new WelcomerCommand();
                v83[0] = var4_3;
                this.d(v83);
                v84 = new Object[2];
                v84[1] = new SuffixCommand();
                v84[0] = var4_3;
                this.d(v84);
                v85 = new Object[2];
                v85[1] = new RPCCommand();
                v85[0] = var4_3;
                this.d(v85);
                this.c.sort(Comparator.comparing((Function<ClientComponent4, String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, a(), (Ldev/boze/client/gui/components/ClientComponent4;)Ljava/lang/String;)()));
            }
            
            v16 = var6_4;
lbl509:
            // 2 sources

            if (var2_2 > 0L) {
                if (v16 != false) break block20;
            }
            ** GOTO lbl519
        
            {
                v16 = ZkmStringPool.a("r", (long)-4127879692821253118L, (long)var2_2);
lbl519:
                // 2 sources

                ZkmStringPool.a("r", (boolean)(v16 == false), (long)-4082854980022909481L, (long)var2_2);
            }
        }
    }

    public void b(Object[] objectArray) {
        String string = (String)objectArray[0];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = new ClientData47(l);
        objectArray2[0] = string;
        this.c(objectArray2);
    }

    public void c(Object[] objectArray) {
        String string = (String)objectArray[0];
        SharedSuggestionProvider sharedSuggestionProvider = (SharedSuggestionProvider)objectArray[1];
        ParseResults parseResults = this.a.parse(string.stripTrailing(), (Object)sharedSuggestionProvider);
        this.a.execute(parseResults);
    }

    public CommandDispatcher a(Object[] objectArray) {
        return this.a;
    }

    public SharedSuggestionProvider a(Object[] objectArray) {
        return this.b;
    }

    /*
     * WARNING - void declaration
     */
    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ClientComponent4 clientComponent4 = (ClientComponent4)objectArray[1];
        long l2 = (l = e ^ l) ^ 0xEC9D9F903DBL;
        CallSite callSite = ZkmStringPool.a("r", (long)3946504888967052934L, (long)l);
        ClientComponent4 clientComponent43 = clientComponent4;
        this.c.removeIf(clientComponent42 -> clientComponent42.a().equals(clientComponent43.a()));
        CallSite callSite2 = callSite;
        
        ClientComponent4 clientComponent44 = clientComponent4;
        this.d.values().removeIf(clientComponent42 -> clientComponent42.a().equals(clientComponent44.a()));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l2;
        objectArray2[0] = this.a;
        clientComponent4.a(objectArray2);
        this.c.add(clientComponent4);
        this.d.put(clientComponent4.getClass(), clientComponent4);
        if (ZkmStringPool.a("r", (long)3929075926553904178L, (long)l) == false) {
            void var7_7;
            ZkmStringPool.a("r", (int)(++var7_7), (long)3996349757900400463L, (long)l);
        }
    
    }

    public List a(Object[] objectArray) {
        return this.c;
    }
}

