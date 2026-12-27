package me.e4a2.axiompatchplusplus;

import com.moulberry.axiοm.utils.Authorization;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import net.bytebuddy.agent.ByteBuddyAgent;
import net.bytebuddy.agent.builder.AgentBuilder;
import net.bytebuddy.implementation.MethodDelegation;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.instrument.Instrumentation;

import static net.bytebuddy.matcher.ElementMatchers.named;

public class AxiomPatchPlusPlus implements ModInitializer {
	public static final String MOD_ID = "axiompatchplusplus";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private void makeConfig(){
		try {
			AutoConfig.register(Config.class, JanksonConfigSerializer::new);
        }catch (Exception ignore){

		}
	}
	@Override
	public void onInitialize() {
		if (FabricLoader.getInstance().isModLoaded("cloth-config") || Runtime.version().feature() == 25) {
			makeConfig();
		}
		Instrumentation inst = ByteBuddyAgent.install();
		new AgentBuilder.Default()
				.disableClassFormatChanges()
				.with(AgentBuilder.RedefinitionStrategy.RETRANSFORMATION)
				.with(AgentBuilder.InitializationStrategy.NoOp.INSTANCE)
				.with(AgentBuilder.TypeStrategy.Default.REDEFINE)
				.type(named("com.moulberry.axi\u03BFm.utils.Authorization"))
				.transform((builder, type, cl, module, dom) -> {
					return builder
							.method(named("getMeta"))
							.intercept(MethodDelegation.to(AuthPatch.class))
							.method(named("checkCommercial"))
							.intercept(MethodDelegation.to(AuthPatch.class))
							.method(named("checkServer"))
							.intercept(MethodDelegation.to(AuthPatch.class))
							.method(named("hasCommercialLicense"))
							.intercept(MethodDelegation.to(AuthPatch.class));

				}).installOn(inst);
					try {
						Class<?> auth = Class.forName(
								"com.moulberry.axi\u03BFm.utils.Authorization",
								false,
								Authorization.class.getClassLoader());
						inst.retransformClasses(auth);


		}catch (Exception e){}
	}
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

}
