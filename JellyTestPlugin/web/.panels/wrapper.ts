import { mount } from "svelte"
import Jelly_Test from "../src/widgets/JellyTestWidget.svelte"
import Homepage from "../src/docs/Homepage.svelte"
import Manager from "../src/manager.ts"
const mappings = {
"Jelly Test": Jelly_Test,
"Homepage": Homepage,
}
export default function load(id: string, target: HTMLElement, props: any){
if(id == "Manager"){
return Manager
}
return mount(mappings[id], {target: target, props: props})
}