package com.tauleaf.gammastyx;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//Если вы определяете ссылочную переменную, тип которой — интерфейс, то любой объект, который
//вы ей присваиваете, должен быть экземпляром класса, реализующего этот интерфейс.

//Fabric Loader использует fabric.mod.json для обнаружения и загрузки вашего мода. Мод обычно
//содержит по крайней мере один класс инициализатора, который должен реализовывать один из
//интерфейсов ModInitializer, ClientModInitializer и DedicatedServerModInitializer.

//Ctrl + E
//Shift+Shift
//Ctrl + H

// region Example

// endregion

// TODO: add custom Item and sound.
/* FIXME: for new Item fix bugs and
          fix problem with entity
*/

public class GammaStyx implements ModInitializer {
	//Это id моего мода, он нужен, чтобы зарегистрировать мой мод.
	public static final String MOD_ID = "gamma-styx";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
		LOGGER.info("\n\n\nThis is place, where print LOGGER.info\n\n\n");
		System.out.println("This is fabric sout.");
		//При вызове метода класса происходит его статическая инициализация, если он не был загружен
		//ранее. Это означает, что вычисляются все поля static. Для этого и нужен фиктивный метод initialize
		GammaItem.initialize();

	}
}