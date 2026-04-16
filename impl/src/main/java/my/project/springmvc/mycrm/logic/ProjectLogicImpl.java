/**
 * Copyright (c) 2026 MKSOL.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at:
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Support this project: https://xmyworkspace.com/learn
 */

package my.project.springmvc.mycrm.logic;

import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;

import my.project.springmvc.mycrm.model.Item;

/**
 * Implementation of {@link ProjectLogic}
 * 
 * @author Mike Jennings (mike_jennings@unc.edu), ThachLN@gmail.com
 *
 */
@Slf4j
public class ProjectLogicImpl implements ProjectLogic {

	/**
	 * {@inheritDoc}
	 */
	public List<Item> getItems() {
		
		List<Item> items = new ArrayList<Item>();
		
        items.add(new Item(1, "hello"));
        items.add(new Item(2, "world"));
		
		return items;
		
	}
	
	/**
	 * init - perform any actions required here for when this bean starts up
	 */
	public void init() {
		log.info("init");
	}

}
