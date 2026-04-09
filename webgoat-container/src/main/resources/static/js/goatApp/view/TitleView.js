define(['jquery',
	'underscore',
	'backbone'],
function($,_,Backbone) {
	return Backbone.View.extend({
		el:'#header #lesson-title-wrapper',
		
		render:function(title) {
			var safeTitle = _.escape(polyglot.t(title));
			var lessonTitleEl = $('<h1>',{id:'lesson-title',text:safeTitle});
			this.$el.html(lessonTitleEl);
		}
	});
});