function viewSongs() {
	const extraSongs = document.querySelectorAll(".extra-song");
	const button = document.getElementById("viewMoreButton");
	const isHidden = extraSongs[0].style.display === "none";
	
	for (let i = 0; i < extraSongs.length; i++) {
		extraSongs[i].style.display = isHidden ? "table-row" : "none";
	}
	
	button.textContent = isHidden ? "View Less" : "View More"; 
}